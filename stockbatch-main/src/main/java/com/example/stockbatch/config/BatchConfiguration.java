package com.example.stockbatch.config;

import com.example.stockbatch.listener.JobCompletionNotificationListener;
import com.example.stockbatch.model.StockData;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.configuration.annotation.EnableBatchProcessing;
import org.springframework.batch.core.configuration.annotation.JobBuilderFactory;
import org.springframework.batch.core.configuration.annotation.StepBuilderFactory;
import org.springframework.batch.core.launch.support.RunIdIncrementer;
import org.springframework.batch.item.database.JpaItemWriter;
import org.springframework.batch.item.file.FlatFileItemReader;
import org.springframework.batch.item.file.LineMapper;
import org.springframework.batch.item.file.mapping.DefaultLineMapper;
import org.springframework.batch.item.file.mapping.FieldSetMapper;
import org.springframework.batch.item.file.transform.DelimitedLineTokenizer;
import org.springframework.batch.item.file.transform.FieldSet;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;
import org.springframework.validation.BindException;

import javax.persistence.EntityManagerFactory;

@Configuration
@EnableBatchProcessing
public class BatchConfiguration {

    @Autowired
    public JobBuilderFactory jobBuilderFactory;

    @Autowired
    public StepBuilderFactory stepBuilderFactory;

    @Autowired
    private EntityManagerFactory entityManagerFactory;

    // A helper method to safely parse a String to a Double
    private Double safeParseDouble(String s) {
        if (s == null || s.trim().isEmpty() || s.trim().equals("-")) {
            return null;
        }
        try {
            return Double.parseDouble(s.trim());
        } catch (NumberFormatException e) {
            return null;
        }
    }

    // A helper method to safely parse a String to a Long
    private Long safeParseLong(String s) {
        if (s == null || s.trim().isEmpty() || s.trim().equals("-")) {
            return null;
        }
        try {
            return Long.parseLong(s.trim());
        } catch (NumberFormatException e) {
            return null;
        }
    }


    @Bean
    public FlatFileItemReader<StockData> reader() {
        FlatFileItemReader<StockData> reader = new FlatFileItemReader<>();
        reader.setResource(new ClassPathResource("stock.csv"));
        reader.setLinesToSkip(1); // Skip header

        // This LineMapper is the core of the solution
        reader.setLineMapper(new DefaultLineMapper<>() {{
            setLineTokenizer(new DelimitedLineTokenizer()); // Default is comma delimiter
            setFieldSetMapper(fieldSet -> {
                StockData stockData = new StockData();
                // Map by index - this is robust
                stockData.setKey(fieldSet.readString(0));
                stockData.setSymbol(fieldSet.readString(1));
                stockData.setSeries(fieldSet.readString(2));
                stockData.setDate(fieldSet.readString(3));
                stockData.setPrevClose(safeParseDouble(fieldSet.readString(4)));
                stockData.setOpenPrice(safeParseDouble(fieldSet.readString(5)));
                stockData.setHighPrice(safeParseDouble(fieldSet.readString(6)));
                stockData.setLowPrice(safeParseDouble(fieldSet.readString(7)));
                stockData.setLastPrice(safeParseDouble(fieldSet.readString(8)));
                stockData.setClosePrice(safeParseDouble(fieldSet.readString(9)));
                stockData.setAveragePrice(safeParseDouble(fieldSet.readString(10)));
                stockData.setTotalTradedQuantity(safeParseLong(fieldSet.readString(11)));
                stockData.setTurnover(safeParseDouble(fieldSet.readString(12)));
                stockData.setNoOfTrades(safeParseLong(fieldSet.readString(13)));
                stockData.setDeliverableQty(safeParseLong(fieldSet.readString(14)));
                stockData.setDlyQtToTradedQtyPercentage(safeParseDouble(fieldSet.readString(15)));
                stockData.setDailyChange(safeParseDouble(fieldSet.readString(16)));
                stockData.setDailyChangePercentage(fieldSet.readString(17));
                stockData.setOnBalanceVolumeObv(fieldSet.readString(18));
                stockData.setObvIndicator(fieldSet.readString(19));
                stockData.setAccumulationDistributionIndicatorAd(fieldSet.readString(20));
                stockData.setFastStochastic14DayK(safeParseDouble(fieldSet.readString(21)));
                stockData.setSlowStochastic3DayD(safeParseDouble(fieldSet.readString(22)));
                stockData.setSma20(safeParseDouble(fieldSet.readString(23)));
                stockData.setSma50(safeParseDouble(fieldSet.readString(24)));
                stockData.setSma100(safeParseDouble(fieldSet.readString(25)));
                stockData.setSma200(safeParseDouble(fieldSet.readString(26)));
                stockData.setEma5(safeParseDouble(fieldSet.readString(27)));
                stockData.setEma13(safeParseDouble(fieldSet.readString(28)));
                stockData.setEma9(safeParseDouble(fieldSet.readString(29)));
                stockData.setEma12(safeParseDouble(fieldSet.readString(30)));
                stockData.setEma26(safeParseDouble(fieldSet.readString(31)));
                stockData.setMacd12d26d(safeParseDouble(fieldSet.readString(32)));
                stockData.setMacdIndicator(safeParseDouble(fieldSet.readString(33)));
                stockData.setRsUpMoves(safeParseDouble(fieldSet.readString(34)));
                stockData.setRsDownMoves(safeParseDouble(fieldSet.readString(35)));
                stockData.setRs(safeParseDouble(fieldSet.readString(36)));
                stockData.setRsi14(safeParseDouble(fieldSet.readString(37)));
                stockData.setWilliamsPercentage14(safeParseDouble(fieldSet.readString(38)));
                stockData.setAdx(safeParseDouble(fieldSet.readString(39)));
                stockData.setAdxTrend(fieldSet.readString(40));
                stockData.setAdxDirection(safeParseDouble(fieldSet.readString(41)));
                stockData.setChaikenMoneyFlowVolume(fieldSet.readString(42));
                stockData.setChaikenMoneyFlow(safeParseDouble(fieldSet.readString(43)));
                stockData.setChaikenSignal(fieldSet.readString(44));
                return stockData;
            });
        }});

        return reader;
    }

    @Bean
    public JpaItemWriter<StockData> writer() {
        JpaItemWriter<StockData> writer = new JpaItemWriter<>();
        writer.setEntityManagerFactory(entityManagerFactory);
        return writer;
    }

    @Bean
    public Job importStockDataJob(JobCompletionNotificationListener listener, Step step1) {
        return jobBuilderFactory.get("importStockDataJob")
                .incrementer(new RunIdIncrementer())
                .listener(listener)
                .flow(step1)
                .end()
                .build();
    }

    @Bean
    public Step step1(JpaItemWriter<StockData> writer) {
        return stepBuilderFactory.get("step1")
                .<StockData, StockData>chunk(1000) // Increased chunk size for better performance
                .reader(reader())
                .writer(writer)
                .build();
    }
}