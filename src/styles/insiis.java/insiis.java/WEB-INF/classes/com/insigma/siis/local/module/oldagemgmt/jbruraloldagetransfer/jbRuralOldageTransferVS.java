/*     */ package WEB.com.insigma.siis.local.module.oldagemgmt.jbruraloldagetransfer;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.sys.print.PrintManager;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.CollectRuleDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.oldage.bs.jbRuralOldageTransferBS;
/*     */ import com.insigma.siis.local.business.oldage.entity.Ac69;
/*     */ import com.insigma.siis.local.business.ruralmgmt.entity.Acn1;
/*     */ import com.insigma.siis.local.business.transfer.util.DateFactory;
/*     */ import com.insigma.siis.local.module.oldagemgmt.jbruraloldagetransfer.Grid1DataDTO;
/*     */ import com.insigma.siis.local.module.oldagemgmt.jbruraloldagetransfer.accountDTO;
/*     */ import com.insigma.siis.local.module.oldagemgmt.jbruraloldagetransfer.jbRuralOldageTransferTDO;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Date;
/*     */ import java.util.LinkedList;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ public class jbRuralOldageTransferVS
/*     */   extends VSSupport
/*     */ {
/*     */   public List<Grid1DataDTO> selectGird(Long aac001, String eac061, String money_y) throws AppException {
/*  30 */     HBSession sess = HBUtil.getHBSession();
/*  31 */     List<Acn1> li_acn1 = sess.createQuery("from Acn1 where aac001=" + aac001).list();
/*  32 */     List<Grid1DataDTO> li_dto = new ArrayList<Grid1DataDTO>();
/*  33 */     for (int i = 0; i < li_acn1.size(); i++) {
/*  34 */       Long m; Grid1DataDTO dto = new Grid1DataDTO();
/*  35 */       dto.setAac001(aac001);
/*  36 */       dto.setAae079(Long.valueOf(20101231L));
/*  37 */       dto.setMoney_s(((Acn1)li_acn1.get(i)).getAae058());
/*  38 */       dto.setEac046(doCountm(DateFactory.DateTranLong8(((Acn1)li_acn1.get(i)).getEae046()).intValue(), ((Acn1)li_acn1.get(i)).getAae058()));
/*  39 */       if (eac061 != null && !"".equals(eac061)) {
/*  40 */         dto.setEac061(Long.valueOf(Long.parseLong(eac061)));
/*     */       } else {
/*  42 */         dto.setEac061(DateFactory.DateTranLong6(new Date()));
/*  43 */       }  dto.setEac062(DateFactory.DateTranLong8(((Acn1)li_acn1.get(i)).getEae046()));
/*  44 */       int eac046 = Math.round(dto.getEac046().floatValue());
/*     */       
/*  46 */       if (money_y == null || money_y.equals("0") || money_y.equals("")) {
/*  47 */         m = Long.valueOf(920L);
/*  48 */         dto.setYear_m(Double.valueOf(920.0D));
/*     */       } else {
/*     */         
/*  51 */         m = Long.valueOf(Math.round(Double.parseDouble(money_y)));
/*  52 */         dto.setYear_m(Double.valueOf(Double.parseDouble(money_y)));
/*     */       } 
/*     */       
/*  55 */       if (eac046 % m.longValue() != 0L) {
/*     */         
/*  57 */         Long year = Long.valueOf(eac046 / m.longValue() + 1L);
/*  58 */         if (year.longValue() > 15L) {
/*  59 */           dto.setYear_s(Long.valueOf(180L));
/*     */         } else {
/*  61 */           dto.setYear_s(Long.valueOf(year.longValue() * 12L));
/*     */         } 
/*     */       } else {
/*     */         
/*  65 */         Long year = Long.valueOf(eac046 / m.longValue());
/*  66 */         if (year.longValue() <= 15L)
/*     */         {
/*     */           
/*  69 */           dto.setYear_s(Long.valueOf(year.longValue() * 12L));
/*     */         }
/*     */       } 
/*     */       
/*  73 */       li_dto.add(dto);
/*     */     } 
/*  75 */     return li_dto;
/*     */   }
/*     */   public CollectRuleDTO Countyearm(Long eac061) throws AppException {
/*  78 */     jbRuralOldageTransferBS ubs = new jbRuralOldageTransferBS();
/*  79 */     Long aaz289 = Long.valueOf(1201L);
/*  80 */     Long aae035 = Long.valueOf(0L);
/*     */     
/*  82 */     return ubs.getAic020ByPayBaseControl(aaz289, aae035);
/*     */   }
/*     */   public Long save(jbRuralOldageTransferTDO JBCalcDTO) throws AppException {
/*  85 */     jbRuralOldageTransferBS bs = new jbRuralOldageTransferBS();
/*  86 */     Long aaz002 = null;
/*     */     try {
/*  88 */       aaz002 = BusinessLogBS.initializeBusLog("T20010", "1");
/*  89 */     } catch (Exception e) {
/*  90 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*     */     } 
/*  92 */     JBCalcDTO.setAaz002(aaz002);
/*  93 */     bs.save(JBCalcDTO);
/*     */ 
/*     */     
/*  96 */     AuditManager.addAudit(aaz002);
/*  97 */     PrintManager.addBillPrint("JX01010117", "", "aaz002 " + aaz002, true, 1);
/*  98 */     System.out.println(aaz002);
/*  99 */     return aaz002;
/*     */   }
/*     */ 
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/* 104 */     jbRuralOldageTransferBS bs = new jbRuralOldageTransferBS(aaz002);
/* 105 */     bs.audit();
/* 106 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Double doCountm(int eac062, Double money_s) throws AppException {
/* 112 */     List<accountDTO> list = new LinkedList<accountDTO>();
/* 113 */     accountDTO dto1 = new accountDTO();
/* 114 */     dto1.setAccount("0.12");
/* 115 */     dto1.setyear_s("19950601");
/* 116 */     dto1.setyear_e("19961231");
/* 117 */     list.add(dto1);
/* 118 */     accountDTO dto2 = new accountDTO();
/* 119 */     dto2.setAccount("0.088");
/* 120 */     dto2.setyear_s("19970101");
/* 121 */     dto2.setyear_e("19971231");
/* 122 */     list.add(dto2);
/* 123 */     accountDTO dto3 = new accountDTO();
/* 124 */     dto3.setAccount("0.068");
/* 125 */     dto3.setyear_s("19980101");
/* 126 */     dto3.setyear_e("19980630");
/* 127 */     list.add(dto3);
/* 128 */     accountDTO dto4 = new accountDTO();
/* 129 */     dto4.setAccount("0.050");
/* 130 */     dto4.setyear_s("19980701");
/* 131 */     dto4.setyear_e("19990630");
/* 132 */     list.add(dto4);
/* 133 */     accountDTO dto5 = new accountDTO();
/* 134 */     dto5.setAccount("0.025");
/* 135 */     dto5.setyear_s("19990701");
/* 136 */     dto5.setyear_e("20071231");
/* 137 */     list.add(dto5);
/* 138 */     accountDTO dto6 = new accountDTO();
/* 139 */     dto6.setAccount("0.0414");
/* 140 */     dto6.setyear_s("20080101");
/* 141 */     dto6.setyear_e("20081031");
/* 142 */     list.add(dto6);
/* 143 */     accountDTO dto7 = new accountDTO();
/* 144 */     dto7.setAccount("0.036");
/* 145 */     dto7.setyear_s("20081101");
/* 146 */     dto7.setyear_e("20081130");
/* 147 */     list.add(dto7);
/* 148 */     accountDTO dto8 = new accountDTO();
/* 149 */     dto8.setAccount("0.0252");
/* 150 */     dto8.setyear_s("20081201");
/* 151 */     dto8.setyear_e("20081231");
/* 152 */     list.add(dto8);
/* 153 */     accountDTO dto9 = new accountDTO();
/* 154 */     dto9.setAccount("0.0225");
/* 155 */     dto9.setyear_s("20090101");
/* 156 */     dto9.setyear_e("20101031");
/* 157 */     list.add(dto9);
/* 158 */     accountDTO dto10 = new accountDTO();
/* 159 */     dto10.setAccount("0.025");
/* 160 */     dto10.setyear_s("20101101");
/* 161 */     dto10.setyear_e("20101231");
/* 162 */     list.add(dto10);
/*     */     
/* 164 */     int j = DateUtil.monthsBetween_D(Long.valueOf(20101231L), Long.valueOf(eac062));
/* 165 */     eac062 /= 100;
/* 166 */     Double lilv = Double.valueOf(0.0D);
/* 167 */     Double benli = money_s;
/* 168 */     Double lixi = Double.valueOf(1.0D);
/*     */     
/* 170 */     Double lixiz = Double.valueOf(0.0D);
/* 171 */     Double lixi2 = Double.valueOf(0.0D);
/* 172 */     Double d = Double.valueOf(1.0D);
/* 173 */     for (int i = 0; i < j; i++) {
/* 174 */       int eac062k = DateUtil.addMonths(eac062, i + 1);
/*     */ 
/*     */       
/* 177 */       for (int k = 0; k < 10; k++) {
/* 178 */         if (eac062k >= Long.valueOf(((accountDTO)list.get(k)).getyear_s()).intValue() / 100 && eac062k <= Long.valueOf(((accountDTO)list.get(k)).getyear_e()).intValue() / 100)
/*     */         {
/* 180 */           lilv = Double.valueOf(((accountDTO)list.get(k)).getAccount());
/*     */         }
/*     */       } 
/* 183 */       if (!lilv.equals(lixi2) && i != 0) {
/* 184 */         lixi = Double.valueOf(lixi.doubleValue() * benli.doubleValue());
/* 185 */         d = Double.valueOf(1.0D);
/*     */       } 
/* 187 */       benli = Double.valueOf(Math.pow(1.0D + lilv.doubleValue(), d.doubleValue() / 12.0D));
/* 188 */       d = Double.valueOf(d.doubleValue() + 1.0D);
/* 189 */       if (i == j - 1) {
/* 190 */         lixi = Double.valueOf(lixi.doubleValue() * benli.doubleValue());
/*     */       }
/*     */ 
/*     */       
/* 194 */       lixi2 = lilv;
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 199 */     money_s = Double.valueOf(money_s.doubleValue() * lixi.doubleValue());
/* 200 */     return money_s;
/*     */   }
/*     */   
/*     */   public int checkpeople(Long aac001) throws AppException {
/*     */     int i;
/* 205 */     HBSession session = HBUtil.getHBSession();
/* 206 */     Query query1 = session
/* 207 */       .createQuery("from Ac69 a where a.aac001=:aac001 and aac181  is null");
/* 208 */     query1.setLong("aac001", aac001.longValue());
/*     */     
/* 210 */     List<Ac69> list1 = query1.list();
/* 211 */     if (list1.size() > 0) {
/* 212 */       throw new AppException("璇ヤ汉鍛樺凡鍙傚姞杩囨姌绠椾笟鍔?");
/*     */     }
/* 214 */     jbRuralOldageTransferBS bs = new jbRuralOldageTransferBS();
/*     */     
/* 216 */     List<Ac02> list = jbRuralOldageTransferBS.getAc02info(aac001);
/* 217 */     if (list.size() > 0) {
/* 218 */       i = 1;
/*     */     } else {
/* 220 */       i = 0;
/*     */     } 
/* 222 */     return i;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\oldagemgmt\jbruraloldagetransfer\jbRuralOldageTransferVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
