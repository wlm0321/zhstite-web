/*     */ package WEB.com.insigma.siis.local.business.oldage.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.accountmanage.bs.AB02DTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonPublicDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac22;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.entity.Aa50;
/*     */ import com.insigma.siis.local.business.common.entity.Ab01;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.ICN10;
/*     */ import com.insigma.siis.local.module.oldagemgmt.jbpaygradechanges.JBpaygradechangesDTO;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.Date;
/*     */ import java.util.List;
/*     */ import org.hibernate.Hibernate;
/*     */ import org.hibernate.Query;
/*     */ import org.hibernate.SQLQuery;
/*     */ import org.hibernate.type.Type;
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
/*     */ public class JBpaygradechangesBS
/*     */   extends BSSupport
/*     */ {
/*     */   public Object save(JBpaygradechangesDTO dto) throws AppException {
/*  62 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/*  63 */     eventDto.setAaz002(dto.getAaz002());
/*  64 */     List<AB02DTO> list3Lst = dto.getList3Data();
/*  65 */     eventDto.setAaz309("AC22");
/*  66 */     HBSession sess = HBUtil.getHBSession();
/*  67 */     String name = SysUtil.getCacheCurrentUser().getUser().getUsername();
/*  68 */     SysCal syscal = new SysCal();
/*     */ 
/*     */     
/*  71 */     for (int i = 0; i < list3Lst.size(); i++) {
/*  72 */       Long aaz308 = null;
/*     */       try {
/*  74 */         aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/*  75 */       } catch (Exception e) {
/*  76 */         throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */       } 
/*  78 */       Query query = sess.createQuery("from Ac20 where aac001=:aac001 and aae140=:aae140  ");
/*  79 */       query.setLong("aac001", Long.valueOf(dto.getAac001()).longValue());
/*  80 */       query.setString("aae140", ((AB02DTO)list3Lst.get(i)).getAae140());
/*  81 */       List<Ac20> ac20List = query.list();
/*  82 */       Ac22 ac22 = new Ac22();
/*  83 */       ac22.setAaz308(aaz308);
/*  84 */       ac22.setAaz159(((Ac20)ac20List.get(0)).getAaz159());
/*  85 */       ac22.setAaa027(((AB02DTO)list3Lst.get(i)).getAaa027());
/*  86 */       ac22.setAaz001(Long.valueOf(dto.getAaz001_1()));
/*  87 */       ac22.setAac001(Long.valueOf(dto.getAac001()));
/*  88 */       ac22.setAae140(((AB02DTO)list3Lst.get(i)).getAae140());
/*  89 */       ac22.setEzd001(((AB02DTO)list3Lst.get(i)).getEzd001());
/*  90 */       ac22.setEac066(((Ac20)ac20List.get(0)).getEac066());
/*  91 */       ac22.setAae030(((Ac20)ac20List.get(0)).getAae030());
/*  92 */       ac22.setAac050("29");
/*  93 */       ac22.setAaz289(Long.valueOf(((AB02DTO)list3Lst.get(i)).getAaz289()));
/*  94 */       ac22.setAab033(((AB02DTO)list3Lst.get(i)).getAab033());
/*  95 */       ac22.setAic020(((AB02DTO)list3Lst.get(i)).getAic020());
/*  96 */       ac22.setAaz157(((Ac20)ac20List.get(0)).getAaz157());
/*  97 */       ac22.setAae036(HBUtil.getSysdate());
/*  98 */       ac22.setAae011(name);
/*  99 */       ac22.setEaz132("2");
/*     */       
/* 101 */       sess.save(ac22);
/*     */     } 
/*     */     
/* 104 */     sess.flush();
/*     */ 
/*     */     
/* 107 */     return null;
/*     */   }
/*     */   public void audit(Long aaz002) throws AppException {
/* 110 */     HBSession sess = HBUtil.getHBSession();
/* 111 */     Query query = sess.createQuery("from Aa50 where aaz002=:aaz002 and aaz309='AC22'");
/* 112 */     query.setLong("aaz002", aaz002.longValue());
/* 113 */     List<Aa50> aa50List = query.list();
/* 114 */     for (int i = 0; i < aa50List.size(); i++) {
/* 115 */       Query query1 = sess.createQuery("from Ac22 where aaz308=:aaz308 ");
/* 116 */       query1.setLong("aaz308", ((Aa50)aa50List.get(i)).getAaz308().longValue());
/* 117 */       List<Ac22> ac22List = query1.list();
/* 118 */       Query query2 = sess.createQuery("from Ac20 where aaz159=:aaz159 and aae140=:aae140 and aac001=:aac001 ");
/* 119 */       query2.setLong("aaz159", ((Ac22)ac22List.get(0)).getAaz159().longValue());
/* 120 */       query2.setString("aae140", ((Ac22)ac22List.get(0)).getAae140());
/* 121 */       query2.setLong("aac001", ((Ac22)ac22List.get(0)).getAac001().longValue());
/* 122 */       List<Ac20> ac20List = query2.list();
/* 123 */       Ac20 ac20 = ac20List.get(0);
/* 124 */       ac20.setAaz001(((Ac22)ac22List.get(0)).getAaz001());
/* 125 */       ac20.setAaz289(((Ac22)ac22List.get(0)).getAaz289());
/* 126 */       ac20.setEaz132("2");
/* 127 */       ac20.setAic020(((Ac22)ac22List.get(0)).getAic020());
/* 128 */       sess.update(ac20);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getAab001(Long aaz001) throws AppException {
/* 137 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 139 */     Ab01 ab01 = (Ab01)sess.load(Ab01.class, aaz001);
/* 140 */     return ab01.getAab001();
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
/*     */   public String findPersonHK(Long aac001) throws AppException {
/* 155 */     Query query = HBUtil.getHBSession().createQuery(
/* 156 */         "from Ac20 a where a.aac001=:aac001 and a.aae140='12'");
/* 157 */     query.setLong("aac001", aac001.longValue());
/* 158 */     List<Ac20> ac20Lst = query.list();
/* 159 */     PersonPublicDTO dto = new PersonPublicDTO();
/* 160 */     if (ac20Lst.isEmpty()) {
/* 161 */       return null;
/*     */     }
/* 163 */     return ((Ac20)ac20Lst.get(0)).getAac013();
/*     */   }
/*     */ 
/*     */   
/*     */   public int updateICN10(Long aac001) throws AppException {
/* 168 */     HBSession session = HBUtil.getHBSession();
/* 169 */     String hql = "from ICN10 where aac001 = ?";
/* 170 */     Query query = session.createQuery(hql);
/* 171 */     query.setLong(0, aac001.longValue());
/* 172 */     List<ICN10> ICN10List = query.list();
/* 173 */     if (ICN10List.size() > 0) {
/*     */       
/* 175 */       ((ICN10)ICN10List.get(0)).setDcbj("2");
/* 176 */       ((ICN10)ICN10List.get(0)).setBlbj("2");
/* 177 */       ((ICN10)ICN10List.get(0)).setAae036h(new Date());
/* 178 */       session.save(ICN10List.get(0));
/* 179 */       return 1;
/*     */     } 
/* 181 */     return 0;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getPersonType(Long aac001) throws AppException {
/* 192 */     HBSession session = HBUtil.getHBSession();
/* 193 */     String hql = "from Ac01 where aac001 = ?";
/* 194 */     Query query = session.createQuery(hql);
/* 195 */     query.setLong(0, aac001.longValue());
/* 196 */     Ac01 ac01 = (Ac01)query.uniqueResult();
/* 197 */     hql = "select bac150 from bc15 where aac147 = :aac147";
/* 198 */     SQLQuery sQLQuery = session.createSQLQuery(hql).addScalar("bac150", (Type)Hibernate.STRING);
/* 199 */     sQLQuery.setString("aac147", ac01.getAae135());
/* 200 */     List<String> strs = sQLQuery.list();
/* 201 */     if (strs.size() == 0) {
/* 202 */       return null;
/*     */     }
/* 204 */     return strs.get(0);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\oldage\bs\JBpaygradechangesBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
