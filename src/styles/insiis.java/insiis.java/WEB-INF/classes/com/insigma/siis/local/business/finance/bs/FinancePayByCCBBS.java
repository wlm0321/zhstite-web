/*     */ package WEB.com.insigma.siis.local.business.finance.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.print.PrintManager;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.finance.bs.Ad11DTO;
/*     */ import com.insigma.siis.local.business.finance.bs.Adc1DTO;
/*     */ import com.insigma.siis.local.business.finance.bs.CCBSrevice;
/*     */ import com.insigma.siis.local.business.finance.bs.PerBankAccountDTO;
/*     */ import com.insigma.siis.local.business.finance.entity.Ad11;
/*     */ import com.insigma.siis.local.business.finance.entity.Ad77;
/*     */ import com.insigma.siis.local.business.finance.entity.Adc1;
/*     */ import com.insigma.siis.local.business.finance.entity.Adc2;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.KeyAndValueDTO;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.text.SimpleDateFormat;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Date;
/*     */ import java.util.List;
/*     */ import java.util.Locale;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class FinancePayByCCBBS
/*     */   extends BSSupport
/*     */ {
/*     */   private Adc1DTO adc1DTO;
/*     */   private Long aaz002;
/*     */   private List<Long> ead001list;
/*     */   
/*     */   public List<Ad11DTO> checkCCBPay(List<Ad11DTO> list, String ccbflag) throws AppException {
/*  44 */     HBSession sess = HBUtil.getHBSession();
/*  45 */     List<Ad11DTO> list_return = new ArrayList<Ad11DTO>();
/*  46 */     Query query = null;
/*  47 */     for (Ad11DTO ad11DTO : list) {
/*  48 */       query = sess.createQuery("select count(a) from Adc1 a, Adc2 b where a.ead184=b.ead184 and a.ead202='1' and b.ead001=:ead001");
/*  49 */       query.setLong("ead001", ad11DTO.getEad001().longValue());
/*  50 */       int num = Integer.valueOf(query.list().get(0).toString()).intValue();
/*  51 */       if (num > 0) {
/*  52 */         ad11DTO.setCcbflag("鏄?);
/*  53 */         if (ccbflag != null && ccbflag.equals("1")) {
/*  54 */           list_return.add(ad11DTO); continue;
/*     */         } 
/*  56 */         if (ccbflag == null || ccbflag.equals(""))
/*  57 */           list_return.add(ad11DTO); 
/*     */         continue;
/*     */       } 
/*  60 */       ad11DTO.setCcbflag("鍚?);
/*  61 */       if (ccbflag != null && ccbflag.equals("0")) {
/*  62 */         list_return.add(ad11DTO); continue;
/*     */       } 
/*  64 */       if (ccbflag == null || ccbflag.equals("")) {
/*  65 */         list_return.add(ad11DTO);
/*     */       }
/*     */     } 
/*     */ 
/*     */     
/*  70 */     return list_return;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public PerBankAccountDTO getPerBankAccountDTO(Long aac001, String aaa082) throws AppException {
/*  81 */     if (aac001 == null || aac001.longValue() == 0L) {
/*  82 */       throw new AppException("浜哄憳ID涓嶈兘涓虹┖");
/*     */     }
/*  84 */     HBSession session = HBUtil.getHBSession();
/*  85 */     Query query = session.createQuery("from Ad77 a where a.aac001=:aac001 and a.aaa082=:aaa082");
/*  86 */     query.setLong("aac001", aac001.longValue());
/*  87 */     query.setString("aaa082", aaa082);
/*  88 */     List<Ad77> list = query.list();
/*  89 */     PerBankAccountDTO dto = new PerBankAccountDTO();
/*  90 */     if (list != null && list.size() > 0) {
/*  91 */       CopyIgnoreProperty.copy(list.get(0), dto);
/*     */     } else {
/*  93 */       Ac01 ac01 = (Ac01)session.load(Ac01.class, aac001);
/*  94 */       dto.setAac003(ac01.getAac003());
/*  95 */       dto.setAae136(ac01.getAae135());
/*     */     } 
/*  97 */     return dto;
/*     */   }
/*     */ 
/*     */   
/*     */   public KeyAndValueDTO<String, String> save() throws AppException {
/* 102 */     HBSession sess = HBUtil.getHBSession();
/* 103 */     Double sum = Double.valueOf(0.0D);
/* 104 */     StringBuffer ead184buf = new StringBuffer();
/* 105 */     ead184buf.append("1");
/* 106 */     ead184buf.append(this.adc1DTO.getAae140());
/* 107 */     SimpleDateFormat sdf = new SimpleDateFormat("", Locale.SIMPLIFIED_CHINESE);
/* 108 */     sdf.applyPattern("yyyyMMddHHmmss");
/* 109 */     String time = sdf.format(new Date());
/* 110 */     ead184buf.append(time);
/* 111 */     String rand1 = String.valueOf(Math.random() * 10.0D).substring(0, 1);
/* 112 */     ead184buf.append(rand1);
/* 113 */     String rand2 = String.valueOf(Math.random() * 10.0D).substring(0, 1);
/* 114 */     ead184buf.append(rand2);
/* 115 */     String rand3 = String.valueOf(Math.random() * 10.0D).substring(0, 1);
/* 116 */     ead184buf.append(rand3);
/* 117 */     String ead184 = ead184buf.toString();
/* 118 */     for (Long e : this.ead001list) {
/* 119 */       Ad11 ad11 = (Ad11)sess.load(Ad11.class, e);
/* 120 */       sum = Double.valueOf(sum.doubleValue() + ad11.getEad031().doubleValue());
/* 121 */       Adc2 adc2 = new Adc2();
/* 122 */       Long ead203 = Long.valueOf(HBUtil.getSequence("SQ_EAD203"));
/* 123 */       adc2.setEad203(ead203);
/* 124 */       adc2.setEad184(ead184);
/* 125 */       adc2.setEad001(ad11.getEad001());
/* 126 */       sess.save(adc2);
/*     */     } 
/* 128 */     Adc1 adc1 = new Adc1();
/* 129 */     BeanUtil.propertyCopy(this.adc1DTO, adc1);
/* 130 */     adc1.setAae002((new SysCal()).getPjym());
/* 131 */     adc1.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 132 */     adc1.setAae036(HBUtil.getSysdate());
/* 133 */     adc1.setEaz106(sum);
/* 134 */     adc1.setAae117("0");
/* 135 */     adc1.setEad184(ead184);
/* 136 */     adc1.setAaz002(this.aaz002);
/* 137 */     Double ead205 = Double.valueOf(0.0D);
/* 138 */     if (adc1.getEad202().equals("1")) {
/* 139 */       adc1.setEad204("0");
/*     */     }
/* 141 */     if (adc1.getEad202().equals("2")) {
/* 142 */       Query query = sess.createQuery("select a.aaa102 from Aa10 a where a.aaa100='EAD205' and a.aae100='1'");
/* 143 */       List<String> list = query.list();
/* 144 */       if (list.size() != 1) {
/* 145 */         throw new AppException("鑾峰彇鎺堟潈閲戦涓婇檺鍑洪敊锛?);
/*     */       }
/* 147 */       ead205 = Double.valueOf(((String)list.get(0)).toString());
/* 148 */       if (adc1.getEaz106().doubleValue() <= ead205.doubleValue()) {
/* 149 */         adc1.setEad204("0");
/* 150 */         adc1.setEad205(ead205);
/*     */       } else {
/*     */         
/* 153 */         adc1.setEad204("1");
/* 154 */         adc1.setEad205(ead205);
/*     */       } 
/*     */     } 
/*     */     
/* 158 */     sess.save(adc1);
/* 159 */     sess.flush();
/* 160 */     KeyAndValueDTO<String, String> dto = new KeyAndValueDTO();
/* 161 */     if (adc1.getEad202().equals("2")) {
/* 162 */       if (adc1.getEad204().equals("0")) {
/*     */         try {
/* 164 */           CCBSrevice.sCCB04(adc1.getEad184());
/* 165 */         } catch (Exception e) {
/* 166 */           adc1.setAae117("3");
/* 167 */           Date date = HBUtil.getSysdate();
/* 168 */           adc1.setEad185(date);
/* 169 */           sess.update(adc1);
/*     */         } 
/* 171 */         sess.flush();
/* 172 */         Adc1 adc1_end = (Adc1)sess.load(Adc1.class, adc1.getEad184());
/*     */         
/* 174 */         if (adc1_end.getAae117().equals("1")) {
/* 175 */           dto.setKey("21");
/* 176 */           dto.setValue(String.valueOf(adc1.getEad184()) + ":杞处鎴愬姛");
/*     */         }
/*     */         else {
/*     */           
/* 180 */           dto.setKey("20");
/* 181 */           dto.setValue(String.valueOf(adc1.getEad184()) + ":杞处澶辫触锛? + adc1_end.getEaz110());
/*     */         } 
/* 183 */         PrintManager.addBillPrint("YW01010046", "", "ead184 " + adc1.getEad184(), true, 1);
/*     */       } else {
/* 185 */         dto.setKey("22");
/* 186 */         dto.setValue("瓒呰繃涓婇檺閲戦锛? + ead205.toString() + "鍏冿紝闇€杩涜鎺堟潈锛?);
/*     */       } 
/* 188 */       return dto;
/*     */     } 
/* 190 */     dto.setKey("11");
/* 191 */     dto.setValue(adc1.getEad184());
/* 192 */     PrintManager.addBillPrint("YW01010045", "", "ead184 " + adc1.getEad184(), true, 1);
/* 193 */     return dto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void check(String ead202, List<Long> ead001list) throws AppException {
/* 200 */     HBSession sess = HBUtil.getHBSession();
/* 201 */     Query query = null;
/* 202 */     for (Long ead001 : ead001list) {
/* 203 */       query = sess.createQuery("select a from Adc1 a, Adc2 b where a.ead184=b.ead184 and b.ead001=:ead001")
/* 204 */         .setLong("ead001", ead001.longValue());
/* 205 */       List<Adc1> list = query.list();
/* 206 */       if (list.size() > 0) {
/* 207 */         for (int i = 0; i < list.size(); i++) {
/* 208 */           if (ead202.equals("1") && ((Adc1)list.get(i)).getEad202().equals("1")) {
/* 209 */             throw new AppException("宸叉湁鏁版嵁杩涜涓€娆℃€ф敮浠橈紝涓嶅厑璁稿啀娆¤繘琛屼竴娆℃€ф敮浠橈紒");
/*     */           }
/* 211 */           if (ead202.equals("1") && ((Adc1)list.get(i)).getEad202().equals("2") && !((Adc1)list.get(i)).getAae117().equals("4")) {
/* 212 */             throw new AppException("宸叉湁鏁版嵁杩涜杞处鏀粯锛屼笉鍏佽鍐嶆杩涜涓€娆℃€ф敮浠橈紒");
/*     */           }
/* 214 */           if (ead202.equals("2") && ((Adc1)list.get(i)).getEad202().equals("2")) {
/* 215 */             throw new AppException("宸叉湁鏁版嵁杩涜杞处鏀粯锛屼笉鍏佽鍐嶆杩涜杞处鏀粯锛?);
/*     */           }
/* 217 */           if (ead202.equals("2") && ((Adc1)list.get(i)).getEad202().equals("1")) {
/* 218 */             throw new AppException("宸叉湁鏁版嵁杩涜杞处鏀粯锛屼笉鍏佽鍐嶆杩涜涓€娆℃€ф敮浠橈紒");
/*     */           }
/*     */         } 
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public Adc1DTO getAdc1DTO() {
/* 227 */     return this.adc1DTO;
/*     */   }
/*     */   public void setAdc1DTO(Adc1DTO adc1DTO) {
/* 230 */     this.adc1DTO = adc1DTO;
/*     */   }
/*     */   public Long getAaz002() {
/* 233 */     return this.aaz002;
/*     */   }
/*     */   
/*     */   public void setAaz002(Long aaz002) {
/* 237 */     this.aaz002 = aaz002;
/*     */   }
/*     */   
/*     */   public List<Long> getEad001list() {
/* 241 */     return this.ead001list;
/*     */   }
/*     */   
/*     */   public void setEad001list(List<Long> ead001list) {
/* 245 */     this.ead001list = ead001list;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\finance\bs\FinancePayByCCBBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
