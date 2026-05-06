/*     */ package WEB.com.insigma.siis.local.business.landlessmgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.Ac01DataDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac05;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ac24;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.ArchivesPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.InsuranceRelation;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.InsuranceRelationInterFace;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insurereg.Ac02DTO;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insurereg.Ac20DTO;
/*     */ import com.insigma.siis.local.module.landlessmgmt.landlessfundcalc.BathAlertretireDTO;
/*     */ import com.insigma.siis.local.util.CopyEventBeanExtends;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ public class BathAlertretireEventBS
/*     */   extends BSSupport {
/*     */   private List<Ac05> ac05List;
/*     */   
/*     */   public BathAlertretireEventBS() {
/*  31 */     if (this.ac05List == null) {
/*  32 */       this.ac05List = new ArrayList<Ac05>();
/*     */     }
/*     */   }
/*     */   
/*     */   public void audit() throws AppException {
/*  37 */     HBSession session = HBUtil.getHBSession();
/*  38 */     ArchivesPublicBS bs = new ArchivesPublicBS();
/*  39 */     List<Ac02DTO> list_ac02 = new ArrayList<Ac02DTO>();
/*  40 */     List<Ac20DTO> list_ac20 = new ArrayList<Ac20DTO>();
/*  41 */     String name = SysUtil.getCacheCurrentUser().getUser().getUsername();
/*  42 */     for (int i = 0; i < this.ac05List.size(); i++) {
/*  43 */       Query query_ac02 = session.createQuery("from Ac02 a where a.aaz159=:aaz159");
/*  44 */       query_ac02.setLong("aaz159", ((Ac05)this.ac05List.get(i)).getAaz159().longValue());
/*  45 */       List<Ac02> ac02Lst = query_ac02.list();
/*  46 */       Ac02 ac02 = ac02Lst.get(0);
/*  47 */       Ac02DTO ac02dto = new Ac02DTO();
/*  48 */       CopyEventBeanExtends.copy(ac02, ac02dto);
/*  49 */       ac02dto.setEac070("1");
/*  50 */       ac02dto.setEaz132("4");
/*  51 */       ac02dto.setEac040("4");
/*  52 */       ac02dto.setAae031(((Ac05)this.ac05List.get(i)).getAae035());
/*  53 */       ac02dto.setAaz308(((Ac05)this.ac05List.get(i)).getAaz308());
/*  54 */       ac02dto.setAae011(name);
/*  55 */       ac02dto.setAae036(HBUtil.getSysdate());
/*  56 */       list_ac02.add(ac02dto);
/*     */       
/*  58 */       Query query_ac20 = session.createQuery("from Ac20 a where a.aaz159=:aaz159 and a.aac031 in ('1','2')");
/*  59 */       query_ac20.setLong("aaz159", ((Ac05)this.ac05List.get(i)).getAaz159().longValue());
/*  60 */       List<Ac20> ac20Lst = query_ac20.list();
/*  61 */       if (ac20Lst != null && !ac20Lst.isEmpty()) {
/*  62 */         Ac20 ac20 = ac20Lst.get(0);
/*  63 */         Ac20DTO ac20dto = new Ac20DTO();
/*  64 */         CopyEventBeanExtends.copy(ac20, ac20dto);
/*  65 */         ac20dto.setAac031("3");
/*  66 */         ac20dto.setEaz132("4");
/*  67 */         ac20dto.setAae031(((Ac05)this.ac05List.get(i)).getAae035());
/*  68 */         ac20dto.setAaz308(((Ac05)this.ac05List.get(i)).getAaz308());
/*  69 */         ac20dto.setAae011(name);
/*  70 */         ac20dto.setAae036(HBUtil.getSysdate());
/*  71 */         list_ac20.add(ac20dto);
/*     */       } 
/*     */     } 
/*  74 */     if (list_ac20 == null || list_ac20.isEmpty()) {
/*  75 */       bs.insuredRelationMaintain(list_ac02, null, (InsuranceRelationInterFace)new InsuranceRelation());
/*     */     } else {
/*  77 */       bs.insuredRelationMaintain(list_ac02, ((Ac20DTO)list_ac20.get(0)).getEac066(), (InsuranceRelationInterFace)new InsuranceRelation());
/*  78 */       bs.entrustRelationMaintain(list_ac20, ((Ac20DTO)list_ac20.get(0)).getEac066(), (InsuranceRelationInterFace)new InsuranceRelation());
/*     */     } 
/*     */     
/*  81 */     session.flush();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void load(Long aaz308) throws AppException {
/*  87 */     Query query_ac05 = HBUtil.getHBSession().createQuery(
/*  88 */         "from Ac05 a where a.aaz308=:aaz308");
/*  89 */     query_ac05.setLong("aaz308", aaz308.longValue());
/*  90 */     List<Ac05> list = query_ac05.list();
/*  91 */     if (list != null && !list.isEmpty()) {
/*  92 */       this.ac05List.addAll(list);
/*     */     }
/*     */   }
/*     */   
/*     */   public Object save(BathAlertretireDTO dto) throws AppException {
/*  97 */     HBSession sess = HBUtil.getHBSession();
/*  98 */     String name = SysUtil.getCacheCurrentUser().getUser().getUsername();
/*  99 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/* 100 */     eventDto.setAaz002(dto.getAaz002());
/* 101 */     eventDto.setAaz309("AC05");
/* 102 */     List<Ac01DataDTO> list = dto.getAc01Data();
/* 103 */     for (int i = 0; i < list.size(); i++) {
/* 104 */       Query query_ac20 = sess.createQuery("from Ac20 a where a.aaz159=:aaz159 and a.aac031 in ('1','2')");
/* 105 */       query_ac20.setLong("aaz159", ((Ac01DataDTO)list.get(i)).getAaz159().longValue());
/* 106 */       List<Ac20> ac20Lst = query_ac20.list();
/* 107 */       Long aaz308 = null;
/*     */       try {
/* 109 */         aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 110 */       } catch (Exception e) {
/* 111 */         throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */       } 
/* 113 */       Ac05 ac05 = new Ac05();
/* 114 */       ac05.setAaz308(aaz308);
/* 115 */       ac05.setAac050(dto.getAac050());
/* 116 */       ac05.setAaz159(((Ac01DataDTO)list.get(i)).getAaz159());
/* 117 */       ac05.setAae035(Long.valueOf(dto.getAae035().longValue()));
/* 118 */       ac05.setAae160(dto.getAae160());
/* 119 */       ac05.setAae036(HBUtil.getSysdate());
/* 120 */       ac05.setAae011(name);
/* 121 */       sess.save(ac05);
/* 122 */       if (ac20Lst != null && !ac20Lst.isEmpty()) {
/* 123 */         Ac24 ac24 = new Ac24();
/* 124 */         ac24.setAaz308(aaz308);
/* 125 */         ac24.setEae001("AC20");
/* 126 */         ac24.setAaz162(Long.valueOf(HBUtil.getSequence("SQ_AAZ162")));
/* 127 */         ac24.setAae122("AAC031");
/* 128 */         ac24.setAae123(((Ac20)ac20Lst.get(0)).getAac031());
/* 129 */         ac24.setAae124("3");
/* 130 */         ac24.setAae121("涓汉缂磋垂鐘舵€?);
/* 131 */         sess.save(ac24);
/*     */         
/* 133 */         Ac24 ac24_n = new Ac24();
/* 134 */         ac24_n.setAaz162(Long.valueOf(HBUtil.getSequence("SQ_AAZ162")));
/* 135 */         ac24_n.setAaz308(aaz308);
/* 136 */         ac24_n.setEae001("AC02");
/* 137 */         ac24_n.setAae122("EAC070");
/* 138 */         ac24_n.setAae123("0");
/* 139 */         ac24_n.setAae124("1");
/* 140 */         ac24_n.setAae121("浜彈寰呴亣鐘舵€?鍦ㄨ亴銆佸緟閫€浼戙€侀€€浼?");
/* 141 */         sess.save(ac24_n);
/*     */       }
/*     */       else {
/*     */         
/* 145 */         Ac24 ac24_n = new Ac24();
/* 146 */         ac24_n.setAaz162(Long.valueOf(HBUtil.getSequence("SQ_AAZ162")));
/* 147 */         ac24_n.setAaz308(aaz308);
/* 148 */         ac24_n.setEae001("AC02");
/* 149 */         ac24_n.setAae122("EAC070");
/* 150 */         ac24_n.setAae123("0");
/* 151 */         ac24_n.setAae124("1");
/* 152 */         ac24_n.setAae121("浜彈寰呴亣鐘舵€?鍦ㄨ亴銆佸緟閫€浼戙€侀€€浼?");
/* 153 */         sess.save(ac24_n);
/*     */       } 
/*     */     } 
/*     */     
/* 157 */     return null;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\landlessmgmt\bs\BathAlertretireEventBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
