/*     */ package WEB.com.insigma.siis.local.business.fundcollect.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.IdCardManageBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonPublicDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Aa18;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ac43;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import com.insigma.siis.local.module.fundcollection.jbpaymentdataimport.JBAccountInfoDTO;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ import org.hibernate.SQLQuery;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class JBAccountImportBS
/*     */   extends BSSupport
/*     */   implements IEvent
/*     */ {
/*     */   private List<com.insigma.siis.local.business.fundcollect.bs.JBAccountImportBS> items;
/*     */   
/*     */   public List<com.insigma.siis.local.business.fundcollect.bs.JBAccountImportBS> getItems() {
/*  31 */     return this.items;
/*     */   }
/*     */   
/*     */   public void setItems(List<com.insigma.siis.local.business.fundcollect.bs.JBAccountImportBS> items) {
/*  35 */     this.items = items;
/*     */   }
/*     */   
/*     */   public List<JBAccountInfoDTO> checkAccountInfoIsRight(List<JBAccountInfoDTO> items) throws AppException {
/*  39 */     HBSession session = HBUtil.getHBSession();
/*  40 */     IdCardManageBS idCardManageBS = new IdCardManageBS();
/*  41 */     PersonPublicBS personPublicBS = new PersonPublicBS();
/*  42 */     for (JBAccountInfoDTO dto : items) {
/*  43 */       PersonPublicDTO personPubDto = personPublicBS.findPersonInfoByIdCard(dto.getaae135());
/*  44 */       dto.setFlag("1");
/*  45 */       if (dto.getaae135() == null || dto.getaae135().equals("") || dto.getaac013() == null || dto.getaae003() == null || dto.getaae003().equals("") || dto.getaac013().equals("") || dto.getaae058() == null || dto.getaae058().equals("") || dto.getaac003() == null || dto.getaac003().equals("") || dto.getAaz289s() == null || dto.getAaz289s().equals("")) {
/*  46 */         dto.setFlag("0");
/*  47 */         dto.setErrorMessage("鎻愪緵鐨勪汉鍛樹俊鎭笉瀹屾暣");
/*     */       } else {
/*  49 */         String aae135 = idCardManageBS.checkIdCard(dto.getaae135());
/*  50 */         if (aae135.equalsIgnoreCase("Error")) {
/*  51 */           dto.setFlag("0");
/*  52 */           dto.setErrorMessage("浜哄憳韬唤璇佹湁璇?);
/*     */           continue;
/*     */         } 
/*     */         try {
/*  56 */           String aac003 = personPubDto.getAac003();
/*  57 */           if (!aac003.equals(dto.getaac003()))
/*  58 */           { dto.setFlag("0");
/*  59 */             dto.setErrorMessage("浜哄憳韬唤璇佺浉鍚屼絾濮撳悕涓嶅悓"); } 
/*  60 */         } catch (Exception e) {
/*  61 */           dto.setFlag("0");
/*  62 */           dto.setErrorMessage("浜哄憳韬唤璇佹湁璇?);
/*     */         } 
/*     */         
/*  65 */         StringBuffer sb = new StringBuffer("from Ac01 a where a.aae135=:aae135 and a.aac003=:aac003 ");
/*  66 */         String hql = sb.toString();
/*  67 */         Query query = session.createQuery(hql);
/*  68 */         query.setString("aae135", dto.getaae135());
/*  69 */         query.setString("aac003", dto.getaac003());
/*  70 */         List<Ac01> list_ac01 = query.list();
/*     */         
/*  72 */         if (list_ac01 == null || list_ac01.isEmpty()) {
/*  73 */           dto.setFlag("0");
/*  74 */           dto.setErrorMessage("鍩虹妗ｆ淇℃伅涓嶅瓨鍦?);
/*     */         } 
/*     */         try {
/*  77 */           Long aac001 = ((Ac01)list_ac01.get(0)).getAac001();
/*     */           
/*  79 */           StringBuffer sb1 = new StringBuffer("from Ac20 a where a.aac001=:aac001 and a.aae140='12' ");
/*  80 */           String hql1 = sb1.toString();
/*  81 */           Query query1 = session.createQuery(hql1);
/*  82 */           query1.setLong("aac001", aac001.longValue());
/*  83 */           List<Ac20> list_ac20 = query1.list();
/*  84 */           dto.setaab001(String.valueOf(((Ac20)list_ac20.get(0)).getAaz001()));
/*     */           
/*  86 */           dto.setaac001(String.valueOf(((Ac20)list_ac20.get(0)).getAac001()));
/*  87 */           dto.setaaz157(((Ac20)list_ac20.get(0)).getAaz157().toString());
/*  88 */           dto.setaaz159(String.valueOf(((Ac20)list_ac20.get(0)).getAaz159()));
/*     */           
/*  90 */           if (list_ac20 == null || list_ac20.isEmpty()) {
/*  91 */             dto.setFlag("0");
/*  92 */             dto.setErrorMessage("璇ヤ汉鍛樻湭姝ｅ父鍙備繚");
/*     */             continue;
/*     */           } 
/*  95 */           query = session.createQuery("from Ac43 where aaz159=:aaz159 and aaz157>0 and eac002 = '0' and aae017='0' and aaa115 not in ('009','039','029')  and aae003 between :eaz036 and :eaz037 ");
/*     */           
/*  97 */           query.setString("aaz159", dto.getaaz159());
/*  98 */           query.setString("eaz036", String.valueOf(dto.getaae003().substring(0, 4)) + "01");
/*  99 */           query.setString("eaz037", String.valueOf(dto.getaae003().substring(dto.getaae003().length() - 4, dto.getaae003().length())) + "12");
/* 100 */           List<Ac43> list = query.list();
/*     */           
/* 102 */           if (list.size() > 0) {
/* 103 */             dto.setFlag("0");
/* 104 */             dto.setErrorMessage("璇ヤ汉鍛樺湪璇ユ椂闂存宸茬粡缂磋垂");
/*     */ 
/*     */             
/*     */             continue;
/*     */           } 
/* 109 */         } catch (Exception e) {
/* 110 */           dto.setFlag("0");
/* 111 */           dto.setErrorMessage("璇ヤ汉鍛樻湭姝ｅ父鍙備繚");
/*     */         } 
/*     */       } 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 118 */       if (dto.getFlag().equals("1")) {
/* 119 */         if (dto.getjfxz().equals("鎸夊勾缂磋垂")) {
/* 120 */           Long sysyear = Long.valueOf(Long.valueOf(DateUtil.getYM(HBUtil.getSysdate()).intValue()).toString().substring(0, 4));
/* 121 */           if (Long.valueOf(dto.getaae003()).longValue() < 2010L) {
/*     */             
/* 123 */             dto.setjfbt("0");
/*     */           } else {
/*     */             
/* 126 */             Query query_aa18 = session.createQuery("from Aa18 where aaz289=:aaz289 and aac013=:aac013 and eaa021=:eaa021");
/* 127 */             query_aa18.setLong("aaz289", Long.valueOf(dto.getaaz289()).longValue());
/* 128 */             query_aa18.setString("aac013", dto.getaac013());
/* 129 */             query_aa18.setLong("eaa021", Long.valueOf(dto.getaae003()).longValue());
/* 130 */             List<Aa18> aa18lst = query_aa18.list();
/* 131 */             if (aa18lst.size() > 0) {
/* 132 */               if (dto.getaae003().equals(sysyear)) {
/* 133 */                 dto.setjfbt(((Aa18)aa18lst.get(0)).getEaa023().toString());
/* 134 */               } else if (dto.getaae003().equals(sysyear.longValue() - 1L)) {
/* 135 */                 dto.setjfbt("30");
/*     */               } else {
/* 137 */                 dto.setjfbt("0");
/*     */               } 
/*     */             } else {
/*     */               
/* 141 */               dto.setFlag("0");
/* 142 */               dto.setErrorMessage("鎵€灞炲勾搴﹁储鏀胯ˉ璐翠笉瀛樺湪");
/*     */             } 
/*     */           } 
/*     */         } 
/* 146 */         if (dto.getjfxz().equals("涓€娆℃€х即璐?)) {
/*     */           
/* 148 */           Query query_ac43 = session.createQuery("from Ac43 where aaz159=:aaz159 and aaz157>0 and eac002 = '0' and aae017='0' and aaa115 not in ('009','039','029')  and aae003 <=200912 ");
/*     */           
/* 150 */           query_ac43.setString("aaz159", dto.getaaz159());
/* 151 */           List<Ac43> list_ac43 = query_ac43.list();
/*     */           
/* 153 */           Long kssj = Long.valueOf(dto.getaae003().substring(0, 4));
/* 154 */           Long jssj = Long.valueOf(dto.getaae003().substring(5, 9));
/* 155 */           Long jfsj = Long.valueOf(jssj.longValue() - kssj.longValue());
/* 156 */           Long sysyear = Long.valueOf(Long.valueOf(DateUtil.getYM(HBUtil.getSysdate()).intValue()).toString().substring(0, 4));
/*     */           
/* 158 */           SQLQuery query_aa18 = session.createSQLQuery("select sum(eaa023) from Aa18  where eaa021>= :kssj and  eaa021 <= :jssj and aaz289 in(1201,0) and aac013 in(3,0) order by  eaa021 desc");
/* 159 */           query_aa18.setLong("kssj", kssj.longValue());
/* 160 */           query_aa18.setLong("jssj", jssj.longValue());
/*     */ 
/*     */           
/* 163 */           Object obj = query_aa18.uniqueResult();
/*     */           
/* 165 */           for (int i = 0; i < list_ac43.size(); i++) {
/* 166 */             Long jfnd = Long.valueOf(((Ac43)list_ac43.get(i)).getAae003().toString().substring(0, 4));
/* 167 */             if (kssj.longValue() <= jfnd.longValue() && jfnd.longValue() <= jssj.longValue()) {
/* 168 */               dto.setFlag("0");
/* 169 */               dto.setErrorMessage("姝ゆ椂闂存涓凡瀛樺湪缂磋垂璁板綍");
/*     */             } else {
/* 171 */               dto.setjfbt(obj.toString());
/*     */             } 
/*     */           } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 180 */           if (list_ac43.size() <= 0) {
/* 181 */             if (jssj.equals(sysyear)) {
/* 182 */               SQLQuery aa = session.createSQLQuery("select  eaa023  from Aa18  where eaa021>= :sysyear  and aaz289 =:aaz289  and aac013=:aac013 ");
/* 183 */               aa.setLong("sysyear", sysyear.longValue());
/* 184 */               aa.setLong("aaz289", Long.valueOf(dto.getaaz289()).longValue());
/* 185 */               aa.setLong("aac013", Long.valueOf(dto.getaac013()).longValue());
/* 186 */               dto.setjfbt(String.valueOf(Long.valueOf(aa.uniqueResult().toString()).longValue() + 30L)); continue;
/*     */             } 
/* 188 */             if (jssj.equals(Long.valueOf(sysyear.longValue() - 1L))) {
/* 189 */               dto.setjfbt("30"); continue;
/*     */             } 
/* 191 */             dto.setjfbt("0");
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 239 */     return items;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit() throws AppException {}
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void load(Long aaz308) throws AppException {}
/*     */ 
/*     */ 
/*     */   
/*     */   public Object save() throws AppException {
/* 255 */     return null;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\fundcollect\bs\JBAccountImportBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
