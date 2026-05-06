/*     */ package WEB.com.insigma.siis.local.business.oldage.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.IdCardManageBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.oldage.entity.Ic17;
/*     */ import com.insigma.siis.local.module.oldagemgmt.enterprisesteacherimport.EnterprisesTeacherImportDTO;
/*     */ import com.insigma.siis.local.module.oldagemgmt.enterprisesteacherimport.GridData;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class EnterprisesTeacherImportBS
/*     */   extends BSSupport
/*     */ {
/*     */   private Long aaz002;
/*     */   
/*     */   public Long getAaz002() {
/*  25 */     return this.aaz002;
/*     */   }
/*     */   
/*     */   public void setAaz002(Long aaz002) {
/*  29 */     this.aaz002 = aaz002;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public List<EnterprisesTeacherImportDTO> verificationInformation(List<EnterprisesTeacherImportDTO> lists) throws AppException {
/*  35 */     IdCardManageBS idCardManageBS = new IdCardManageBS();
/*     */     
/*  37 */     HBSession sess = HBUtil.getHBSession();
/*  38 */     for (int i = 0; i < lists.size(); i++) {
/*     */       
/*  40 */       String aae135 = idCardManageBS.checkIdCard(((EnterprisesTeacherImportDTO)lists.get(i)).getAae135().trim());
/*  41 */       if (aae135.equalsIgnoreCase("Error")) {
/*  42 */         ((EnterprisesTeacherImportDTO)lists.get(i)).setCwxx("韬唤璇佹牸寮忎笉瀵?);
/*  43 */         ((EnterprisesTeacherImportDTO)lists.get(i)).setFlag("0");
/*     */       } else {
/*     */         
/*  46 */         ((EnterprisesTeacherImportDTO)lists.get(i)).setFlag("1");
/*     */ 
/*     */         
/*  49 */         Query queryAc01 = sess.createQuery("from Ac01 where aae135=:aae135 and aac003=:aac003");
/*  50 */         queryAc01.setString("aae135", ((EnterprisesTeacherImportDTO)lists.get(i)).getAae135().trim());
/*  51 */         queryAc01.setString("aac003", ((EnterprisesTeacherImportDTO)lists.get(i)).getAac003().trim());
/*  52 */         List<Ac01> ac01List = queryAc01.list();
/*  53 */         if (ac01List.size() > 0) {
/*  54 */           ((EnterprisesTeacherImportDTO)lists.get(i)).setFlag("1");
/*  55 */           ((EnterprisesTeacherImportDTO)lists.get(i)).setAac001(((Ac01)ac01List.get(0)).getAac001());
/*     */         } else {
/*  57 */           ((EnterprisesTeacherImportDTO)lists.get(i)).setCwxx("浜哄憳杩樻湭鍋氬熀鏈俊鎭櫥璁?");
/*  58 */           ((EnterprisesTeacherImportDTO)lists.get(i)).setFlag("0");
/*     */           i++;
/*     */         } 
/*  61 */         Query queryIc17 = sess.createQuery("from Ic17 where aac001=:aac001");
/*  62 */         queryIc17.setLong("aac001", ((Ac01)ac01List.get(0)).getAac001().longValue());
/*  63 */         if (queryIc17.list().size() > 0) {
/*  64 */           ((EnterprisesTeacherImportDTO)lists.get(i)).setCwxx("璇ュ浗浼佽亴鏁欏辜鏁欓€€浼戜汉鍛樺凡缁忓瓨鍦ㄤ簡");
/*  65 */           ((EnterprisesTeacherImportDTO)lists.get(i)).setFlag("0");
/*     */         } else {
/*     */           
/*  68 */           ((EnterprisesTeacherImportDTO)lists.get(i)).setFlag("1");
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/*  73 */     return lists;
/*     */   }
/*     */   
/*     */   public void save1(EnterprisesTeacherImportDTO dto) throws AppException {
/*  77 */     Long aaz308 = null;
/*     */     try {
/*  79 */       aaz308 = BusinessLogBS.initializeBusEvent(this.aaz002, "1");
/*  80 */     } catch (Exception e) {
/*  81 */       throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */     } 
/*  83 */     HBSession sess = HBUtil.getHBSession();
/*  84 */     SysCal syscal = new SysCal();
/*  85 */     Ic17 ic17 = new Ic17();
/*  86 */     ic17.setAac001(dto.getAac001());
/*  87 */     ic17.setAaz308(aaz308);
/*  88 */     ic17.setAaz002(this.aaz002);
/*  89 */     ic17.setAae002(syscal.getOpym());
/*  90 */     ic17.setAae135(dto.getAae135());
/*  91 */     ic17.setAac003(dto.getAac003());
/*  92 */     ic17.setEic029(dto.getEic029());
/*  93 */     ic17.setEic032(dto.getEic032());
/*  94 */     ic17.setAac014(dto.getAac014());
/*  95 */     ic17.setEic026(dto.getEic026());
/*  96 */     sess.save(ic17);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void save2(EnterprisesTeacherImportDTO dto) throws AppException {
/* 102 */     HBSession sess = HBUtil.getHBSession();
/* 103 */     SysCal syscal = new SysCal();
/* 104 */     for (int i = 0; i < dto.getGridList().size(); i++) {
/* 105 */       Long aaz308 = null;
/*     */       try {
/* 107 */         aaz308 = BusinessLogBS.initializeBusEvent(this.aaz002, "1");
/* 108 */       } catch (Exception e) {
/* 109 */         throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */       } 
/* 111 */       Ic17 ic17 = new Ic17();
/* 112 */       ic17.setAac001(((GridData)dto.getGridList().get(i)).getAac001());
/* 113 */       ic17.setAaz308(aaz308);
/* 114 */       ic17.setAaz002(this.aaz002);
/* 115 */       ic17.setAae002(syscal.getOpym());
/* 116 */       ic17.setAae135(((GridData)dto.getGridList().get(i)).getAae135());
/* 117 */       ic17.setAac003(((GridData)dto.getGridList().get(i)).getAac003());
/* 118 */       ic17.setEic029(((GridData)dto.getGridList().get(i)).getEic029());
/* 119 */       ic17.setEic032(((GridData)dto.getGridList().get(i)).getEic032());
/* 120 */       ic17.setAac014(((GridData)dto.getGridList().get(i)).getAac014());
/* 121 */       ic17.setEic026(((GridData)dto.getGridList().get(i)).getEic026());
/* 122 */       sess.save(ic17);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\oldage\bs\EnterprisesTeacherImportBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
