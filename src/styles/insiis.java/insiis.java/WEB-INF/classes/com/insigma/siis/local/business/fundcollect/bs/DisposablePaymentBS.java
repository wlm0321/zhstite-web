/*     */ package WEB.com.insigma.siis.local.business.fundcollect.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.SaveOrgInsDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.common.entity.Aa50;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.Ac45DTO;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.PersonInfoDTO;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.StaffPay;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.SubsequentCollectionCalculateIntFace;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ac45;
/*     */ import com.insigma.siis.local.util.CopyEventBeanExtends;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Vector;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ public class DisposablePaymentBS {
/*     */   private Long sno;
/*     */   
/*     */   public DisposablePaymentBS() {}
/*     */   
/*     */   public DisposablePaymentBS(Long aaz002) {
/*  31 */     this.sno = aaz002;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(List<Ac45DTO> list) throws AppException {
/*  37 */     HBSession session = HBUtil.getHBSession();
/*  38 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/*  39 */     Long aaz308 = null;
/*  40 */     if (list == null || list.isEmpty())
/*     */       return; 
/*  42 */     for (int i = 0; i < list.size(); i++) {
/*  43 */       eventDto.setAaz002(this.sno);
/*  44 */       eventDto.setAaz309("AC45");
/*  45 */       Ac45 ac45 = new Ac45();
/*     */       try {
/*  47 */         aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/*  48 */       } catch (Exception e) {
/*  49 */         throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!!");
/*     */       } 
/*  51 */       ((Ac45DTO)list.get(i)).setAaz308(aaz308);
/*  52 */       CopyEventBeanExtends.copy(list.get(i), ac45);
/*  53 */       session.save(ac45);
/*     */     } 
/*  55 */     session.flush();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(SubsequentCollectionCalculateIntFace ifs) throws AppException {
/*  62 */     Query query = HBUtil.getHBSession().createQuery(" from Aa50 a where a.aaz002 =:aaz002 order by a.aaz308 asc");
/*  63 */     query.setLong("aaz002", this.sno.longValue());
/*  64 */     List<Aa50> listAa50 = query.list();
/*  65 */     if (listAa50.size() <= 0) {
/*     */       return;
/*     */     }
/*  68 */     List<Ac45> list = new ArrayList<Ac45>();
/*  69 */     for (int i = 0; i < listAa50.size(); i++) {
/*  70 */       Aa50 aa50 = listAa50.get(i);
/*  71 */       if (aa50.getAaz309().equalsIgnoreCase("AC45"))
/*  72 */         list.addAll(getAc45(aa50.getAaz308())); 
/*     */     } 
/*  74 */     (new StaffPay()).audit(list, ifs);
/*     */   }
/*     */ 
/*     */   
/*     */   public List<Ac45> getAc45(Long aaz308) throws AppException {
/*  79 */     HBSession session = HBUtil.getHBSession();
/*  80 */     Query query = session.createQuery("from Ac45 where aaz308=:aaz308");
/*  81 */     query.setLong("aaz308", aaz308.longValue());
/*  82 */     List<Ac45> list = new ArrayList<Ac45>();
/*  83 */     list = query.list();
/*  84 */     return list;
/*     */   }
/*     */ 
/*     */   
/*     */   public Long getSno() {
/*  89 */     return this.sno;
/*     */   }
/*     */   
/*     */   public void setSno(Long sno) {
/*  93 */     this.sno = sno;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<SaveOrgInsDTO> getOrgInfo(Long aac001) throws AppException {
/* 100 */     List<SaveOrgInsDTO> list_dto = new ArrayList<SaveOrgInsDTO>();
/* 101 */     HBSession session = HBUtil.getHBSession();
/* 102 */     CommonQueryBS query = new CommonQueryBS();
/* 103 */     StringBuffer buffer = new StringBuffer();
/* 104 */     buffer.append("select distinct b.aab001 aab001, a.aaz001 aaz001,a.aab004 aab004 from Ae10 a,Ab01 b,Ac20 c where a.aaz001 = b.aaz001 and b.aaz001 = c.aaz001 and c.aac001= ");
/*     */     
/* 106 */     buffer.append(aac001);
/* 107 */     buffer.append(" and c.aac031 = '1'");
/* 108 */     query.setConnection(session.connection());
/* 109 */     query.setQuerySQL(buffer.toString());
/* 110 */     Vector<?> vector = query.query();
/* 111 */     Iterator<?> iterator = vector.iterator();
/* 112 */     if (iterator.hasNext()) {
/* 113 */       while (iterator.hasNext()) {
/*     */         
/* 115 */         SaveOrgInsDTO dto = new SaveOrgInsDTO();
/* 116 */         HashMap tmp = (HashMap)iterator.next();
/* 117 */         dto.setAab001(tmp.get("aab001").toString());
/* 118 */         dto.setAaz001(Long.valueOf(tmp.get("aaz001").toString()));
/* 119 */         dto.setAab004(tmp.get("aab004").toString());
/* 120 */         list_dto.add(dto);
/*     */       } 
/*     */     }
/* 123 */     return list_dto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<PersonInfoDTO> getOrgPerson(Long aaz001) throws AppException {
/* 134 */     HBSession sess = HBUtil.getHBSession();
/* 135 */     CommonQueryBS query = new CommonQueryBS();
/* 136 */     query.setConnection(sess.connection());
/* 137 */     String sql = "select b.aaz157,b.aaz159,a.aac001,a.eac001,a.aac003,a.aae135,a.aac004,c.aic001 from ac01 a,ac20 b,ac02 c where a.aac001=b.aac001 and c.aaz159=b.aaz159 and b.aaz001='" + 
/* 138 */       aaz001 + "'";
/* 139 */     sql = String.valueOf(sql) + " order by aaz157 desc";
/* 140 */     query.setQuerySQL(sql);
/* 141 */     Vector<?> vector = query.query();
/* 142 */     Iterator<?> iterator = vector.iterator();
/* 143 */     List<PersonInfoDTO> dtolist = new ArrayList<PersonInfoDTO>();
/* 144 */     while (iterator.hasNext()) {
/*     */       
/* 146 */       HashMap tmp = (HashMap)iterator.next();
/* 147 */       PersonInfoDTO dto = new PersonInfoDTO();
/* 148 */       CopyIgnoreProperty.copyHashMap(tmp, dto);
/* 149 */       dtolist.add(dto);
/*     */     } 
/* 151 */     return dtolist;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\fundcollect\bs\DisposablePaymentBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
