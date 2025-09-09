package com.example.stockbatch.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "stock_data")
public class StockData {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "key_val")
    private String key;
    private String symbol;
    private String series;
    private String date;
    private Double prevClose;
    private Double openPrice;
    private Double highPrice;
    private Double lowPrice;
    private Double lastPrice;
    private Double closePrice;
    private Double averagePrice;
    private Long totalTradedQuantity;
    private Double turnover;
    private Long noOfTrades;
    private Long deliverableQty;
    private Double dlyQtToTradedQtyPercentage;
    private Double dailyChange;
    private String dailyChangePercentage;
    private String onBalanceVolumeObv;
    private String obvIndicator;
    private String accumulationDistributionIndicatorAd;
    private Double fastStochastic14DayK;
    private Double slowStochastic3DayD;
    private Double sma20;
    private Double sma50;
    private Double sma100;
    private Double sma200;
    private Double ema5;
    private Double ema13;
    private Double ema9;
    private Double ema12;
    private Double ema26;
    private Double macd12d26d;
    private Double macdIndicator;
    private Double rsUpMoves;
    private Double rsDownMoves;
    private Double rs;
    private Double rsi14;
    private Double williamsPercentage14;
    private Double adx;
    private String adxTrend;
    private Double adxDirection;
    private String chaikenMoneyFlowVolume;
    private Double chaikenMoneyFlow;
    private String chaikenSignal;
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getKey() {
		return key;
	}
	public void setKey(String key) {
		this.key = key;
	}
	public String getSymbol() {
		return symbol;
	}
	public void setSymbol(String symbol) {
		this.symbol = symbol;
	}
	public String getSeries() {
		return series;
	}
	public void setSeries(String series) {
		this.series = series;
	}
	public String getDate() {
		return date;
	}
	public void setDate(String date) {
		this.date = date;
	}
	public Double getPrevClose() {
		return prevClose;
	}
	public void setPrevClose(Double prevClose) {
		this.prevClose = prevClose;
	}
	public Double getOpenPrice() {
		return openPrice;
	}
	public void setOpenPrice(Double openPrice) {
		this.openPrice = openPrice;
	}
	public Double getHighPrice() {
		return highPrice;
	}
	public void setHighPrice(Double highPrice) {
		this.highPrice = highPrice;
	}
	public Double getLowPrice() {
		return lowPrice;
	}
	public void setLowPrice(Double lowPrice) {
		this.lowPrice = lowPrice;
	}
	public Double getLastPrice() {
		return lastPrice;
	}
	public void setLastPrice(Double lastPrice) {
		this.lastPrice = lastPrice;
	}
	public Double getClosePrice() {
		return closePrice;
	}
	public void setClosePrice(Double closePrice) {
		this.closePrice = closePrice;
	}
	public Double getAveragePrice() {
		return averagePrice;
	}
	public void setAveragePrice(Double averagePrice) {
		this.averagePrice = averagePrice;
	}
	public Long getTotalTradedQuantity() {
		return totalTradedQuantity;
	}
	public void setTotalTradedQuantity(Long totalTradedQuantity) {
		this.totalTradedQuantity = totalTradedQuantity;
	}
	public Double getTurnover() {
		return turnover;
	}
	public void setTurnover(Double turnover) {
		this.turnover = turnover;
	}
	public Long getNoOfTrades() {
		return noOfTrades;
	}
	public void setNoOfTrades(Long noOfTrades) {
		this.noOfTrades = noOfTrades;
	}
	public Long getDeliverableQty() {
		return deliverableQty;
	}
	public void setDeliverableQty(Long deliverableQty) {
		this.deliverableQty = deliverableQty;
	}
	public Double getDlyQtToTradedQtyPercentage() {
		return dlyQtToTradedQtyPercentage;
	}
	public void setDlyQtToTradedQtyPercentage(Double dlyQtToTradedQtyPercentage) {
		this.dlyQtToTradedQtyPercentage = dlyQtToTradedQtyPercentage;
	}
	public Double getDailyChange() {
		return dailyChange;
	}
	public void setDailyChange(Double dailyChange) {
		this.dailyChange = dailyChange;
	}
	public String getDailyChangePercentage() {
		return dailyChangePercentage;
	}
	public void setDailyChangePercentage(String dailyChangePercentage) {
		this.dailyChangePercentage = dailyChangePercentage;
	}
	public String getOnBalanceVolumeObv() {
		return onBalanceVolumeObv;
	}
	public void setOnBalanceVolumeObv(String onBalanceVolumeObv) {
		this.onBalanceVolumeObv = onBalanceVolumeObv;
	}
	public String getObvIndicator() {
		return obvIndicator;
	}
	public void setObvIndicator(String obvIndicator) {
		this.obvIndicator = obvIndicator;
	}
	public String getAccumulationDistributionIndicatorAd() {
		return accumulationDistributionIndicatorAd;
	}
	public void setAccumulationDistributionIndicatorAd(String accumulationDistributionIndicatorAd) {
		this.accumulationDistributionIndicatorAd = accumulationDistributionIndicatorAd;
	}
	public Double getFastStochastic14DayK() {
		return fastStochastic14DayK;
	}
	public void setFastStochastic14DayK(Double fastStochastic14DayK) {
		this.fastStochastic14DayK = fastStochastic14DayK;
	}
	public Double getSlowStochastic3DayD() {
		return slowStochastic3DayD;
	}
	public void setSlowStochastic3DayD(Double slowStochastic3DayD) {
		this.slowStochastic3DayD = slowStochastic3DayD;
	}
	public Double getSma20() {
		return sma20;
	}
	public void setSma20(Double sma20) {
		this.sma20 = sma20;
	}
	public Double getSma50() {
		return sma50;
	}
	public void setSma50(Double sma50) {
		this.sma50 = sma50;
	}
	public Double getSma100() {
		return sma100;
	}
	public void setSma100(Double sma100) {
		this.sma100 = sma100;
	}
	public Double getSma200() {
		return sma200;
	}
	public void setSma200(Double sma200) {
		this.sma200 = sma200;
	}
	public Double getEma5() {
		return ema5;
	}
	public void setEma5(Double ema5) {
		this.ema5 = ema5;
	}
	public Double getEma13() {
		return ema13;
	}
	public void setEma13(Double ema13) {
		this.ema13 = ema13;
	}
	public Double getEma9() {
		return ema9;
	}
	public void setEma9(Double ema9) {
		this.ema9 = ema9;
	}
	public Double getEma12() {
		return ema12;
	}
	public void setEma12(Double ema12) {
		this.ema12 = ema12;
	}
	public Double getEma26() {
		return ema26;
	}
	public void setEma26(Double ema26) {
		this.ema26 = ema26;
	}
	public Double getMacd12d26d() {
		return macd12d26d;
	}
	public void setMacd12d26d(Double macd12d26d) {
		this.macd12d26d = macd12d26d;
	}
	public Double getMacdIndicator() {
		return macdIndicator;
	}
	public void setMacdIndicator(Double macdIndicator) {
		this.macdIndicator = macdIndicator;
	}
	public Double getRsUpMoves() {
		return rsUpMoves;
	}
	public void setRsUpMoves(Double rsUpMoves) {
		this.rsUpMoves = rsUpMoves;
	}
	public Double getRsDownMoves() {
		return rsDownMoves;
	}
	public void setRsDownMoves(Double rsDownMoves) {
		this.rsDownMoves = rsDownMoves;
	}
	public Double getRs() {
		return rs;
	}
	public void setRs(Double rs) {
		this.rs = rs;
	}
	public Double getRsi14() {
		return rsi14;
	}
	public void setRsi14(Double rsi14) {
		this.rsi14 = rsi14;
	}
	public Double getWilliamsPercentage14() {
		return williamsPercentage14;
	}
	public void setWilliamsPercentage14(Double williamsPercentage14) {
		this.williamsPercentage14 = williamsPercentage14;
	}
	public Double getAdx() {
		return adx;
	}
	public void setAdx(Double adx) {
		this.adx = adx;
	}
	public String getAdxTrend() {
		return adxTrend;
	}
	public void setAdxTrend(String adxTrend) {
		this.adxTrend = adxTrend;
	}
	public Double getAdxDirection() {
		return adxDirection;
	}
	public void setAdxDirection(Double adxDirection) {
		this.adxDirection = adxDirection;
	}
	public String getChaikenMoneyFlowVolume() {
		return chaikenMoneyFlowVolume;
	}
	public void setChaikenMoneyFlowVolume(String chaikenMoneyFlowVolume) {
		this.chaikenMoneyFlowVolume = chaikenMoneyFlowVolume;
	}
	public Double getChaikenMoneyFlow() {
		return chaikenMoneyFlow;
	}
	public void setChaikenMoneyFlow(Double chaikenMoneyFlow) {
		this.chaikenMoneyFlow = chaikenMoneyFlow;
	}
	public String getChaikenSignal() {
		return chaikenSignal;
	}
	public void setChaikenSignal(String chaikenSignal) {
		this.chaikenSignal = chaikenSignal;
	}
    
    // Getters and Setters
    // ... (Generate getters and setters for all fields)
}