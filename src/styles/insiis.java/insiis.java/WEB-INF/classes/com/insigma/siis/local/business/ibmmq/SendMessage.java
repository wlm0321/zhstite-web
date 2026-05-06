/*     */ package WEB.com.insigma.siis.local.business.ibmmq;
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.ibmmq.Adfb;
/*     */ import com.insigma.siis.local.business.ibmmq.Adfc;
/*     */ import com.insigma.siis.local.business.ibmmq.ApplyInfo;
/*     */ import com.insigma.siis.local.business.ibmmq.DetailInfo;
/*     */ import com.insigma.siis.local.business.ibmmq.InfoHead;
/*     */ import com.insigma.siis.local.business.ibmmq.InsuranceInfo;
/*     */ import com.insigma.siis.local.business.ibmmq.RequestMessage;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ public class SendMessage {
/*     */   public void SendMessageFiscal(Long preyear, Long premonth, Long preday, Long preno, String jyh) throws AppException {
/*  21 */     if (preyear == null || premonth == null || preday == null || preno == null) {
/*  22 */       throw new AppException("璇疯緭鍏ユ纭殑棰勬敮浠樹笟鍔＄殑骞存湀鏃ユ壒娆″彿");
/*     */     }
/*  24 */     if (jyh == null || jyh.equals("")) {
/*  25 */       throw new AppException("璇疯緭鍏ヤ氦鏄撶爜");
/*     */     }
/*  27 */     if (!jyh.equals("1001") && !jyh.equals("1002") && !jyh.equals("1004") && !jyh.equals("1005") && !jyh.equals("1008") && !jyh.equals("1009"))
/*     */     {
/*     */       
/*  30 */       throw new AppException("璇疯緭鍏ユ纭殑浜ゆ槗鐮?);
/*     */     }
/*     */ 
/*     */     
/*  34 */     HBSession sess = HBUtil.getHBSession();
/*  35 */     List<Adfb> adfbs = new ArrayList<Adfb>();
/*  36 */     List<Adfc> adfcs = new ArrayList<Adfc>();
/*     */     
/*  38 */     Query queryadfb = sess.createQuery("from Adfb where preyear=:preyear and premonth=:premonth and preday=:preday and preno=:preno ");
/*  39 */     queryadfb.setLong("preyear", preyear.longValue());
/*  40 */     queryadfb.setLong("premonth", premonth.longValue());
/*  41 */     queryadfb.setLong("preday", preday.longValue());
/*  42 */     queryadfb.setLong("preno", preno.longValue());
/*  43 */     List<Adfb> adfbList = queryadfb.list();
/*  44 */     if (adfbList.size() == 0)
/*  45 */       throw new AppException("璇ヨ储鏀挎敮浠榠d鏃犳暟鎹紝璇锋鏌?); 
/*  46 */     if (adfbList.size() >= 1) {
/*  47 */       for (int k = 0; k < adfbList.size(); k++) {
/*  48 */         Adfb adfb = new Adfb();
/*  49 */         adfb = adfbList.get(k);
/*  50 */         adfbs.add(adfb);
/*  51 */         Query queryadfc = sess.createQuery("from Adfc where ezd001=:ezd001 and preno=:preno");
/*  52 */         queryadfc.setLong("ezd001", adfb.getEzd001().longValue());
/*  53 */         queryadfc.setLong("preno", preno.longValue());
/*  54 */         List<Adfc> adfcList = queryadfc.list();
/*  55 */         if (adfcList.size() > 0) {
/*  56 */           for (int m = 0; m < adfcList.size(); m++) {
/*  57 */             adfcs.add(adfcList.get(m));
/*     */           }
/*     */         }
/*     */       } 
/*     */     }
/*     */     
/*  63 */     InfoHead infoHead = new InfoHead();
/*  64 */     infoHead.setBbh("101");
/*  65 */     SysCal syscal = new SysCal();
/*  66 */     String sysdate = DateUtil.dateToString(HBUtil.getSysdate(), "yyyyMMdd");
/*  67 */     infoHead.setRq(sysdate);
/*  68 */     infoHead.setPch(preno.toString());
/*  69 */     infoHead.setMsgnumber("0101");
/*  70 */     infoHead.setCzjname("HNSCZJ");
/*  71 */     infoHead.setSender("SBJ");
/*  72 */     infoHead.setRecevier("CZJ");
/*  73 */     infoHead.setCode(jyh);
/*  74 */     infoHead.setMsgstatus("0");
/*     */ 
/*     */     
/*  77 */     List<ApplyInfo> applyInfos = new ArrayList<ApplyInfo>();
/*  78 */     for (int i = 0; i < adfbs.size(); i++) {
/*  79 */       ApplyInfo applyInfo = new ApplyInfo();
/*  80 */       CopyIgnoreProperty.copy(adfbs.get(i), applyInfo);
/*  81 */       applyInfo.setSysDate(sysdate = DateUtil.dateToString(HBUtil.getSysdate(), "yyyyMMdd"));
/*  82 */       applyInfos.add(applyInfo);
/*     */     } 
/*     */ 
/*     */     
/*  86 */     List<DetailInfo> detailInfos = new ArrayList<DetailInfo>();
/*  87 */     for (int j = 0; j < adfcs.size(); j++) {
/*  88 */       DetailInfo detailInfo = new DetailInfo();
/*  89 */       CopyIgnoreProperty.copy(adfcs.get(j), detailInfo);
/*  90 */       detailInfos.add(detailInfo);
/*     */     } 
/*     */     
/*  93 */     RequestMessage requestMessage = new RequestMessage();
/*  94 */     if (jyh.equals("1001")) {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 101 */       InsuranceInfo insuranceinfo = new InsuranceInfo();
/* 102 */       insuranceinfo.setInsuranceCode("10");
/* 103 */       insuranceinfo.setInsuranceName("浼佷笟鍏昏€?);
/* 104 */       insuranceinfo.setStatus("1");
/* 105 */       insuranceinfo.setRecDate(sysdate = DateUtil.dateToString(HBUtil.getSysdate(), "yyyyMMdd"));
/* 106 */       requestMessage.setInsuranceinfo(insuranceinfo);
/* 107 */       requestMessage.setInfohead(infoHead);
/* 108 */       String str = requestMessage.toXml1001();
/*     */ 
/*     */ 
/*     */       
/* 112 */       moreSend(str, "1001");
/* 113 */     } else if (jyh.equals("1002")) {
/*     */ 
/*     */       
/* 116 */       InsuranceInfo insuranceinfo = new InsuranceInfo();
/* 117 */       insuranceinfo.setInsuranceCode("10");
/* 118 */       insuranceinfo.setInsuranceName("浼佷笟鍏昏€?);
/* 119 */       insuranceinfo.setStatus("1");
/* 120 */       insuranceinfo.setRecDate(sysdate = DateUtil.dateToString(HBUtil.getSysdate(), "yyyyMMdd"));
/* 121 */       requestMessage.setInsuranceinfo(insuranceinfo);
/* 122 */       requestMessage.setInfohead(infoHead);
/* 123 */       String str = requestMessage.toXml1002();
/*     */ 
/*     */ 
/*     */       
/* 127 */       moreSend(str, "1002");
/* 128 */     } else if (jyh.equals("1004")) {
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 133 */       requestMessage.setInfohead(infoHead);
/* 134 */       requestMessage.setApplyinfolist(applyInfos);
/* 135 */       requestMessage.setDetailinfolist(detailInfos);
/* 136 */       String str = requestMessage.toXml1004();
/*     */ 
/*     */ 
/*     */       
/* 140 */       moreSend(str, "1004");
/* 141 */     } else if (jyh.equals("1005")) {
/*     */ 
/*     */       
/* 144 */       requestMessage.setInfohead(infoHead);
/* 145 */       requestMessage.setApplyinfolist(applyInfos);
/* 146 */       String str = requestMessage.toXml1005();
/*     */ 
/*     */ 
/*     */       
/* 150 */       moreSend(str, "1005");
/* 151 */     } else if (jyh.equals("1008")) {
/*     */       
/* 153 */       requestMessage.setInfohead(infoHead);
/* 154 */       requestMessage.setApplyinfolist(applyInfos);
/* 155 */       String str = requestMessage.toXml1008();
/*     */ 
/*     */ 
/*     */       
/* 159 */       moreSend(str, "1008");
/* 160 */     } else if (jyh.equals("1009")) {
/*     */ 
/*     */       
/* 163 */       requestMessage.setInfohead(infoHead);
/* 164 */       requestMessage.setApplyinfolist(applyInfos);
/* 165 */       String str = requestMessage.toXml1009();
/*     */       
/* 167 */       moreSend(str, "1009");
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void moreSend(String str, String jym) throws AppException {
/* 190 */     throw new Error("Unresolved compilation problem: \n\tGlobalNames.CZ_RESENDNUMBER cannot be resolved\n");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\ibmmq\SendMessage.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
