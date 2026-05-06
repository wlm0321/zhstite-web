/*     */ package WEB.com.insigma.siis.local.business.fundcollect.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.common.entity.Aa50;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.Ac45DTO;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.StaffFillMed;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.SubsequentCollectionCalculateIntFace;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.SubsequentCollectionDTO;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ac45;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Tybjxx;
/*     */ import com.insigma.siis.local.module.fundcollection.FillMedYear.FillMedDTO;
/*     */ import com.insigma.siis.local.util.CopyEventBeanExtends;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.KeyAndValueDTO;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Vector;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ public class veteransApplyBS
/*     */ {
/*     */   private Long sno;
/*     */   
/*     */   public veteransApplyBS() {}
/*     */   
/*     */   public veteransApplyBS(Long aaz002) {
/*  34 */     this.sno = aaz002;
/*     */   }
/*     */ 
/*     */   
/*     */   public void audit(SubsequentCollectionCalculateIntFace ifs) throws AppException {
/*  39 */     Query query = HBUtil.getHBSession().createQuery(" from Aa50 a where a.aaz002 =:aaz002 order by a.aaz308 asc");
/*  40 */     query.setLong("aaz002", this.sno.longValue());
/*  41 */     List<Aa50> listAa50 = query.list();
/*  42 */     if (listAa50.size() <= 0) {
/*     */       return;
/*     */     }
/*  45 */     List<Ac45> list = new ArrayList<Ac45>();
/*  46 */     for (int i = 0; i < listAa50.size(); i++) {
/*  47 */       Aa50 aa50 = listAa50.get(i);
/*  48 */       if (aa50.getAaz309().equalsIgnoreCase("AC45"))
/*  49 */         list.addAll(getAc45(aa50.getAaz308())); 
/*     */     } 
/*  51 */     (new StaffFillMed()).audit(list, ifs);
/*     */   }
/*     */ 
/*     */   
/*     */   public List<Ac45> getAc45(Long aaz308) throws AppException {
/*  56 */     HBSession session = HBUtil.getHBSession();
/*  57 */     Query query = session.createQuery("from Ac45 where aaz308=:aaz308");
/*  58 */     query.setLong("aaz308", aaz308.longValue());
/*  59 */     List<Ac45> list = new ArrayList<Ac45>();
/*  60 */     list = query.list();
/*  61 */     return list;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public List<KeyAndValueDTO<Long, String>> getMedInsuranceCompany(Long aac001) throws AppException {
/*  67 */     HBSession session = HBUtil.getHBSession();
/*  68 */     CommonQueryBS query = new CommonQueryBS();
/*  69 */     StringBuffer buffer = new StringBuffer();
/*  70 */     buffer.append("select distinct a.aaz001 aaz001,a.aab004 aab004 from Ae10 a,Ab01 b,(select * from Ac20 where aae140='20' union all select * from Ac25 where aae140='20') c where a.aaz001 = b.aaz001 and b.aaz001 = c.aaz001 and c.aac001=");
/*  71 */     buffer.append(aac001);
/*  72 */     query.setConnection(session.connection());
/*  73 */     query.setQuerySQL(buffer.toString());
/*  74 */     Vector<?> vector = query.query();
/*  75 */     Iterator<?> iterator = vector.iterator();
/*  76 */     List<KeyAndValueDTO<Long, String>> list = null;
/*  77 */     if (iterator.hasNext()) {
/*  78 */       list = new ArrayList<KeyAndValueDTO<Long, String>>();
/*  79 */       while (iterator.hasNext()) {
/*     */         
/*  81 */         HashMap tmp = (HashMap)iterator.next();
/*  82 */         KeyAndValueDTO<Long, String> dto = new KeyAndValueDTO();
/*  83 */         if (tmp.containsKey("aaz001"))
/*  84 */           dto.setKey(Long.valueOf(tmp.get("aaz001").toString())); 
/*  85 */         if (tmp.containsKey("aab004"))
/*  86 */           dto.setValue(tmp.get("aab004").toString()); 
/*  87 */         list.add(dto);
/*     */       } 
/*     */     } 
/*  90 */     return list;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public FillMedDTO getMedInsuranceInfo(Long aac001, Long aaz001, String aae140) throws AppException {
/*  97 */     HBSession session = HBUtil.getHBSession();
/*  98 */     CommonQueryBS query = new CommonQueryBS();
/*  99 */     query.setConnection(session.connection());
/* 100 */     String sql = "select a.aaz159,a.aaz157,a.aac001,a.ezd001,a.aac031,b.eac070 from (select * from Ac20 union all select * from Ac25) a,Ac02 b where a.aaz159=b.aaz159 and a.aac001=" + aac001 + " and a.aaz001=" + aaz001 + " and a.aae140='" + aae140 + "'";
/* 101 */     query.setQuerySQL(sql);
/* 102 */     Vector<?> vector = query.query();
/* 103 */     Iterator<?> iterator = vector.iterator();
/* 104 */     FillMedDTO dto = new FillMedDTO();
/* 105 */     if (iterator.hasNext()) {
/* 106 */       while (iterator.hasNext()) {
/* 107 */         HashMap tmp = (HashMap)iterator.next();
/* 108 */         CopyIgnoreProperty.copyHashMap(tmp, dto);
/*     */       } 
/*     */     }
/* 111 */     return dto;
/*     */   }
/*     */   
/*     */   public void save(List<Ac45DTO> list, SubsequentCollectionDTO dto) throws AppException {
/* 115 */     HBSession session = HBUtil.getHBSession();
/* 116 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/* 117 */     Long aaz308 = null;
/* 118 */     if (list == null || list.isEmpty())
/*     */       return; 
/* 120 */     for (int i = 0; i < list.size(); i++) {
/* 121 */       eventDto.setAaz002(this.sno);
/* 122 */       eventDto.setAaz309("AC45");
/* 123 */       Ac45 ac45 = new Ac45();
/*     */       
/* 125 */       if (((Ac45DTO)list.get(i)).getAab033().equalsIgnoreCase("2") && ((Ac45DTO)list.get(i)).getEzd001().equalsIgnoreCase("29") && ((Ac45DTO)list.get(i)).getAaa121().equalsIgnoreCase("A20033")) {
/* 126 */         ((Ac45DTO)list.get(i)).setEzd001("20");
/*     */       }
/*     */       
/*     */       try {
/* 130 */         aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 131 */       } catch (Exception e) {
/* 132 */         throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!!");
/*     */       } 
/* 134 */       ((Ac45DTO)list.get(i)).setAaz308(aaz308);
/* 135 */       CopyEventBeanExtends.copy(list.get(i), ac45);
/* 136 */       session.save(ac45);
/*     */     } 
/* 138 */     Tybjxx ty = new Tybjxx();
/* 139 */     CopyIgnoreProperty.copy(dto, ty);
/* 140 */     ty.setTy001(Long.valueOf(Long.parseLong(HBUtil.getSequence("SB_TY001"))));
/* 141 */     ty.setAaz002(this.sno);
/* 142 */     session.save(ty);
/* 143 */     session.flush();
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\fundcollect\bs\veteransApplyBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
