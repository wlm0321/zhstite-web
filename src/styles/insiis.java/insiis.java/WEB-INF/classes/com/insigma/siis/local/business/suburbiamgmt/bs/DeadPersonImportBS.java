/*     */ package WEB.com.insigma.siis.local.business.suburbiamgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.common.entity.Ae10;
/*     */ import com.insigma.siis.local.business.oldage.bs.BankAccountInfoDTO;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.entity.Ac67;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.entity.Acdb;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.entity.Icn2;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class DeadPersonImportBS
/*     */   extends BSSupport
/*     */   implements IEvent
/*     */ {
/*     */   private List<BankAccountInfoDTO> items;
/*     */   
/*     */   public List<BankAccountInfoDTO> getItems() {
/*  33 */     return this.items;
/*     */   }
/*     */   
/*     */   public void setItems(List<BankAccountInfoDTO> items) {
/*  37 */     this.items = items;
/*     */   }
/*     */ 
/*     */   
/*     */   public List<BankAccountInfoDTO> checkAccountInfoIsRight(List<BankAccountInfoDTO> items, String eac158) {
/*  42 */     String temp = "('12')";
/*  43 */     HBSession session = HBUtil.getHBSession();
/*  44 */     for (BankAccountInfoDTO dto : items) {
/*  45 */       if (!eac158.equals("04")) {
/*     */         
/*  47 */         if (eac158.equals("03")) {
/*  48 */           if (dto.getAae135() == null || dto.getAae135().equals("") || dto.getAac003() == null || dto.getAac003().equals("")) {
/*  49 */             dto.setFlag("0");
/*  50 */             dto.setErrorMessage("鎻愪緵鐨勪汉鍛樹俊鎭笉瀹屾暣"); continue;
/*     */           } 
/*  52 */           StringBuffer sb = new StringBuffer("from Ac01 a where  a.aac003=:aac003 and a.aae135=:aae135");
/*  53 */           String hql = sb.toString();
/*  54 */           Query query = session.createQuery(hql);
/*  55 */           query.setString("aac003", dto.getAac003());
/*  56 */           query.setString("aae135", dto.getAae135());
/*  57 */           List<Ac01> list_ac01 = query.list();
/*  58 */           if (list_ac01 == null || list_ac01.isEmpty()) {
/*  59 */             dto.setFlag("0");
/*  60 */             dto.setErrorMessage("绯荤粺鏃犺浜哄憳淇℃伅");
/*     */             
/*     */             continue;
/*     */           } 
/*     */           
/*  65 */           Long deaddate = new Long(2011L);
/*  66 */           if (dto.getDeaddate() != null) {
/*  67 */             deaddate = Long.valueOf(dto.getDeaddate().substring(0, 4));
/*  68 */             if (deaddate.longValue() >= 2011L) {
/*  69 */               dto.setSzf(Double.valueOf(1400.0D));
/*  70 */             } else if (deaddate.longValue() < 2011L) {
/*  71 */               dto.setSzf(Double.valueOf(1200.0D));
/*     */             } else {
/*  73 */               dto.setSzf(Double.valueOf(0.0D));
/*     */             } 
/*     */           } 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*  80 */           StringBuffer sb_Ac20 = new StringBuffer("from Ac20 a where  a.aac001=:aac001 and a.aae140='12' ");
/*  81 */           String hql_Ac20 = sb_Ac20.toString();
/*  82 */           Query query_Ac20 = session.createQuery(hql_Ac20);
/*  83 */           query_Ac20.setLong("aac001", ((Ac01)list_ac01.get(0)).getAac001().longValue());
/*  84 */           List<Ac20> list_Ac20 = query_Ac20.list();
/*  85 */           if (!list_Ac20.isEmpty()) {
/*  86 */             dto.setAac013(((Ac20)list_Ac20.get(0)).getAac013());
/*     */           }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*  93 */           StringBuffer sb1 = new StringBuffer("from Ac02 a where  a.aac001=:aac001 and a.aae140='12' and a.eac070='0'");
/*  94 */           String hql1 = sb1.toString();
/*  95 */           Query query1 = session.createQuery(hql1);
/*  96 */           query1.setLong("aac001", ((Ac01)list_ac01.get(0)).getAac001().longValue());
/*  97 */           List<Ac02> list_ac02 = query1.list();
/*     */ 
/*     */ 
/*     */           
/* 101 */           dto.setEac001(((Ac01)list_ac01.get(0)).getEac001());
/* 102 */           StringBuffer sb2 = new StringBuffer("from Icn2 b where b.id.aac001=:aac001 and b.id.aae140 in " + temp + " ");
/* 103 */           String hql2 = sb2.toString();
/* 104 */           Query query2 = session.createQuery(hql2);
/* 105 */           query2.setLong("aac001", ((Ac01)list_ac01.get(0)).getAac001().longValue());
/* 106 */           List<Icn2> list_icn2 = query2.list();
/* 107 */           if (!list_ac02.isEmpty()) {
/* 108 */             dto.setEaz998("0");
/* 109 */             dto.setFlag("1");
/* 110 */             dto.setAac001(((Ac01)list_ac01.get(0)).getAac001());
/*     */ 
/*     */             
/* 113 */             if (!list_Ac20.isEmpty()) {
/* 114 */               StringBuffer sb_Ae10 = new StringBuffer("from Ae10 a where  a.aaz001=:aaz001 ");
/* 115 */               String hql_Ae10 = sb_Ae10.toString();
/* 116 */               Query query_Ae10 = session.createQuery(hql_Ae10);
/* 117 */               query_Ae10.setLong("aaz001", ((Ac20)list_Ac20.get(0)).getAaz001().longValue());
/* 118 */               List<Ae10> list_Ae10 = query_Ae10.list();
/* 119 */               dto.setAab004(((Ae10)list_Ae10.get(0)).getAab004());
/*     */             } 
/*     */             continue;
/*     */           } 
/* 123 */           if (!list_icn2.isEmpty()) {
/*     */             
/* 125 */             String hql_ac60 = "from Ac60 a where a.id.aac001=:aac001 and a.aae116='0' and a.id.eae003 in " + temp + " ";
/* 126 */             Query query_ac60 = session.createQuery(hql_ac60);
/* 127 */             query_ac60.setLong("aac001", ((Ac01)list_ac01.get(0)).getAac001().longValue());
/* 128 */             List<Ac60> list_ac60 = query_ac60.list();
/* 129 */             if (list_ac60.isEmpty()) {
/* 130 */               dto.setFlag("0");
/*     */ 
/*     */ 
/*     */               
/* 134 */               dto.setErrorMessage("灞呬繚寰呴亣鍙戞斁妗ｆ淇℃伅涓嶅瓨鍦ㄦ垨鑰呬笉鏄甯稿彂鏀剧姸鎬侊紒"); continue;
/* 135 */             }  if (list_ac60.size() > 1) {
/* 136 */               dto.setFlag("0");
/* 137 */               dto.setErrorMessage("灞呬繚寰呴亣鍙戞斁妗ｆ淇℃伅瀛樺湪澶氭潯璁板綍");
/*     */               
/*     */               continue;
/*     */             } 
/* 141 */             dto.setEnc001(((Icn2)list_icn2.get(0)).getEnc001());
/*     */ 
/*     */             
/* 144 */             String hql_ac60_1 = "from Ac60 a where a.id.aac001=:aac001  ";
/* 145 */             Query query_ac60_1 = session.createQuery(hql_ac60_1);
/* 146 */             query_ac60_1.setLong("aac001", ((Ac01)list_ac01.get(0)).getAac001().longValue());
/* 147 */             List<Ac60> list_ac60_1 = query_ac60_1.list();
/* 148 */             if (list_ac60_1.size() > 1) {
/* 149 */               dto.setMessage("閲嶅浜彈");
/*     */             }
/* 151 */             dto.setEnc001(((Icn2)list_icn2.get(0)).getEnc001());
/*     */             
/* 153 */             StringBuffer sb_Ae10 = new StringBuffer("from Ae10 a where  a.aaz001=:aaz001 ");
/* 154 */             String hql_Ae10 = sb_Ae10.toString();
/* 155 */             Query query_Ae10 = session.createQuery(hql_Ae10);
/* 156 */             query_Ae10.setLong("aaz001", ((Ac60)list_ac60.get(0)).getAaz001().longValue());
/* 157 */             List<Ae10> list_Ae10 = query_Ae10.list();
/* 158 */             dto.setAab004(((Ae10)list_Ae10.get(0)).getAab004());
/*     */ 
/*     */ 
/*     */             
/* 162 */             StringBuffer sb_Ac67 = new StringBuffer("from Ac67 a where  a.aac001=:aac001  and a.eae003='12'  ");
/* 163 */             String hql_Ac67 = sb_Ac67.toString();
/* 164 */             Query query_Ac67 = session.createQuery(hql_Ac67);
/* 165 */             query_Ac67.setLong("aac001", ((Ac60)list_ac60.get(0)).getId().getAac001().longValue());
/* 166 */             List<Ac67> list_Ac67 = query_Ac67.list();
/* 167 */             if (!list_Ac67.isEmpty()) {
/* 168 */               dto.setMoney(((Ac67)list_Ac67.get(0)).getAae019());
/*     */             } else {
/* 170 */               dto.setMoney(Double.valueOf(0.0D));
/*     */             } 
/*     */             
/* 173 */             dto.setAae116(((Ac60)list_ac60.get(0)).getAae116());
/*     */ 
/*     */             
/* 176 */             if (((Icn2)list_icn2.get(0)).getEnc010().equals("0")) {
/* 177 */               dto.setEaz998("1");
/* 178 */               dto.setFlag("1");
/* 179 */               dto.setAac001(((Ac01)list_ac01.get(0)).getAac001());
/*     */               continue;
/*     */             } 
/* 182 */             if (((Icn2)list_icn2.get(0)).getEnc010().equals("1")) {
/* 183 */               dto.setEaz998("2");
/* 184 */               dto.setFlag("1");
/* 185 */               dto.setAac001(((Ac01)list_ac01.get(0)).getAac001()); continue;
/*     */             } 
/* 187 */             dto.setErrorMessage("閫€浼戜汉鍛樼被鍨嬪嚭閿欙紒");
/* 188 */             dto.setFlag("0");
/* 189 */             dto.setAac001(((Ac01)list_ac01.get(0)).getAac001());
/*     */             
/*     */             continue;
/*     */           } 
/* 193 */           dto.setFlag("0");
/* 194 */           dto.setErrorMessage("灞呬繚閫€浼戝湪鑱屽潎鏃犺浜轰俊鎭紒");
/*     */           
/*     */           continue;
/*     */         } 
/*     */         
/* 199 */         if (!eac158.equals("02"))
/*     */         {
/* 201 */           eac158.equals("01");
/*     */         }
/*     */       } 
/*     */     } 
/* 205 */     return items;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit() throws AppException {}
/*     */ 
/*     */ 
/*     */   
/*     */   public void load(Long aaz308) throws AppException {}
/*     */ 
/*     */ 
/*     */   
/*     */   public Object save() throws AppException {
/* 219 */     HBSession session = HBUtil.getHBSession();
/* 220 */     SysCal syscal = new SysCal();
/* 221 */     for (BankAccountInfoDTO dto : this.items) {
/* 222 */       Acdb acdb = new Acdb();
/* 223 */       BeanUtil.propertyCopy(dto, acdb);
/* 224 */       acdb.setAae002(syscal.getPyym());
/* 225 */       acdb.setEae003("12");
/* 226 */       session.save(acdb);
/*     */     } 
/* 228 */     return null;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\suburbiamgmt\bs\DeadPersonImportBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
