/*     */ package WEB.com.insigma.siis.local.business.suburbiamgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.DateUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitChangeEventBS;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac82;
/*     */ import com.insigma.siis.local.business.common.entity.Aa10;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.BenefitChangedDTO;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.BenefitTerminateDTO;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.entity.Icn2;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.entity.Ict1;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class BenefitterminateBS
/*     */   extends BenefitChangeEventBS
/*     */ {
/*     */   private BenefitTerminateDTO benefitTerminateSaveDTO;
/*     */   
/*     */   public void checkJoinInsurance(Long aac001) throws AppException {
/*  37 */     SysCal sysCal = new SysCal();
/*  38 */     int date = sysCal.getPyym().intValue();
/*     */ 
/*     */     
/*  41 */     HBSession sess = HBUtil.getHBSession();
/*  42 */     String hql = "from Ict1 ic where ic.aac001=:aac001";
/*  43 */     Query query = sess.createQuery(hql);
/*  44 */     query.setLong("aac001", aac001.longValue());
/*  45 */     List<Ict1> list = query.list();
/*     */     
/*  47 */     if (list != null && !list.isEmpty()) {
/*  48 */       throw new AppException("宸茬粡鍔炵悊杩囧煄涔″眳姘戝吇鑰佺粓姝㈡敮浠橈紒");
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
/*     */   public BenefitChangedDTO loadBasicMessage(Long aac001) throws AppException {
/*  66 */     HBSession sess = HBUtil.getHBSession();
/*  67 */     String hql = "from Ac60 ac where ac.id.aac001=:aac001 and ac.id.eae003=:eae003";
/*  68 */     Query query = sess.createQuery(hql);
/*  69 */     query.setLong("aac001", aac001.longValue());
/*  70 */     query.setString("eae003", "12");
/*  71 */     List<Ac60> list = query.list();
/*     */     
/*  73 */     if (list.isEmpty()) {
/*  74 */       throw new AppException("璇ヤ汉鍛樹笉鏄煄涔″眳姘戝吇鑰侀€€浼戜汉鍛?涓嶈兘鍔炵悊閫€浼戠粓姝?");
/*     */     }
/*     */     
/*  77 */     Ac60 ac60 = list.get(0);
/*     */ 
/*     */     
/*  80 */     if (ac60.getAae116().equals("2")) {
/*  81 */       throw new AppException("寰呴亣鍙戞斁鐘舵€佸凡缁忔槸缁堟鍙戞斁锛?);
/*     */     }
/*  83 */     if (ac60.getAae116().equals("1")) {
/*  84 */       throw new AppException("寰呴亣鍙戞斁鐘舵€佹槸鏆傚仠鍙戞斁锛岃鍏堝仛鎭㈠锛?);
/*     */     }
/*     */ 
/*     */     
/*  88 */     BenefitChangedDTO benefitChangedDTO = new BenefitChangedDTO();
/*     */     
/*  90 */     hql = "from Icn2 ic where ic.id.aac001=:aac001 ";
/*  91 */     query = sess.createQuery(hql);
/*  92 */     query.setLong("aac001", aac001.longValue());
/*  93 */     Icn2 icn2 = (Icn2)query.uniqueResult();
/*     */     
/*  95 */     benefitChangedDTO.setAaz001(ac60.getAaz001());
/*  96 */     benefitChangedDTO.setAic162(DateUtil.formatDate(icn2.getAic162()));
/*  97 */     benefitChangedDTO.setEae007(ac60.getEae007());
/*     */ 
/*     */     
/* 100 */     benefitChangedDTO.setAaz159(ac60.getAaz159());
/*     */     
/* 102 */     SysCal sysCal = new SysCal();
/* 103 */     int date = sysCal.getPyym().intValue();
/*     */     
/* 105 */     benefitChangedDTO.setEac061(Long.valueOf(date));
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
/* 123 */     String hql2 = "from Ac01 a where a.aac001=:aac001";
/* 124 */     Query query2 = sess.createQuery(hql2);
/* 125 */     query2.setLong("aac001", aac001.longValue());
/* 126 */     Ac01 ac01 = (Ac01)query2.uniqueResult();
/* 127 */     CopyIgnoreProperty.copy(ac01, benefitChangedDTO);
/*     */ 
/*     */     
/* 130 */     String hql_1 = "from Ac20 a where a.aac001=:aac001 and a.aae140='12' ";
/* 131 */     Query query_1 = sess.createQuery(hql_1);
/* 132 */     query_1.setLong("aac001", aac001.longValue());
/* 133 */     Ac20 ac20 = (Ac20)query_1.uniqueResult();
/* 134 */     if (ac20 != null) {
/* 135 */       CopyIgnoreProperty.copy(ac20, benefitChangedDTO);
/*     */     }
/*     */     
/* 138 */     Long aa = null;
/* 139 */     String hql3 = " from Ac82 ic where ic.aac001=:aac001 and  ic.eae003='12' and ic.aae002=:aae002 and ic.aae145<>'11' ";
/* 140 */     Query query3 = sess.createQuery(hql3);
/* 141 */     query3.setLong("aac001", aac001.longValue());
/* 142 */     query3.setLong("aae002", date);
/* 143 */     List<Ac82> list3 = query3.list();
/*     */ 
/*     */ 
/*     */     
/* 147 */     if (list3 != null && !list3.isEmpty()) {
/* 148 */       benefitChangedDTO.setAa(new Long(1L));
/*     */     }
/*     */ 
/*     */     
/* 152 */     hql3 = " from Ac82 ic where ic.aac001=:aac001 and  ic.eae003='12' and ic.aae002=:aae002 and ic.aae145='11' ";
/* 153 */     query3 = sess.createQuery(hql3);
/* 154 */     query3.setLong("aac001", aac001.longValue());
/* 155 */     query3.setLong("aae002", date);
/* 156 */     list3 = query3.list();
/*     */     
/* 158 */     if (list3 != null && !list3.isEmpty()) {
/* 159 */       throw new AppException("璇ヤ汉鍛樺湪鏈笟鍔℃湡鏈夎皟璧勬垨琛ュ彂锛岃鍏堝鐞嗭紝鍐嶅仛缁堟锛?);
/*     */     }
/*     */     
/* 162 */     if (icn2.getEnc010().equals("0")) {
/* 163 */       benefitChangedDTO.setBb(new Long(1L));
/*     */     }
/*     */     
/* 166 */     return benefitChangedDTO;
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
/*     */   public List<String> findOther(Long aac001) throws AppException {
/* 179 */     HBSession sess = HBUtil.getHBSession();
/* 180 */     Query query = sess.createQuery("select b from Ac60 a,Aa10 b where a.id.aac001=:aac001 and a.aae116='0' and a.id.eae003 not like '8%' and a.id.eae003<>'12' and a.id.eae003=b.aaa102  and b.aaa100='EAE003' and b.aae100='1'")
/*     */       
/* 182 */       .setLong("aac001", aac001.longValue());
/* 183 */     List<Aa10> list = query.list();
/*     */     
/* 185 */     if (list.size() <= 0) {
/* 186 */       return null;
/*     */     }
/* 188 */     List<String> list_return = new ArrayList<String>();
/* 189 */     for (Aa10 i : list) {
/* 190 */       String eae003 = new String();
/* 191 */       eae003 = i.getAaa103();
/* 192 */       list_return.add(eae003);
/*     */     } 
/* 194 */     return list_return;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\suburbiamgmt\bs\BenefitterminateBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
