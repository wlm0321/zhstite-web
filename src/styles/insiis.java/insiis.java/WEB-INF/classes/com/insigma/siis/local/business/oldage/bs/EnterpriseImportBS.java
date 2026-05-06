/*     */ package WEB.com.insigma.siis.local.business.oldage.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ab52;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.ArchivesAlterDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.ArchivesAlterDetailDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.ArchivesAlterEventBS;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.oldage.bs.EnterpriseImportDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.OldAgeArchivesAlterDTO;
/*     */ import com.insigma.siis.local.business.oldage.entity.Ic10;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Vector;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ public class EnterpriseImportBS
/*     */   extends ArchivesAlterEventBS
/*     */ {
/*     */   private OldAgeArchivesAlterDTO oldAgeArchivesAlterDTO;
/*     */   
/*     */   public OldAgeArchivesAlterDTO getOldAgeArchivesAlterDTO() {
/*  32 */     return this.oldAgeArchivesAlterDTO;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setOldAgeArchivesAlterDTO(OldAgeArchivesAlterDTO oldAgeArchivesAlterDTO) {
/*  37 */     this.oldAgeArchivesAlterDTO = oldAgeArchivesAlterDTO;
/*     */   }
/*     */   
/*     */   public List<ArchivesAlterDetailDTO> compare() throws AppException {
/*  41 */     Query ac60Query = HBUtil.getHBSession().createQuery(" from Ac60 t where t.id.aac001=:aac001 and t.id.eae003 in('10','11','13','16')");
/*  42 */     ac60Query.setLong("aac001", this.oldAgeArchivesAlterDTO.getAac001().longValue());
/*  43 */     Ac60 oldAc60 = ac60Query.list().get(0);
/*  44 */     Ac60 newAc60 = new Ac60();
/*  45 */     BeanUtil.propertyCopy(oldAc60, newAc60);
/*     */ 
/*     */ 
/*     */     
/*  49 */     newAc60.setAae005(this.oldAgeArchivesAlterDTO.getAae005());
/*  50 */     newAc60.setAae006(this.oldAgeArchivesAlterDTO.getAae006());
/*  51 */     newAc60.setAae007(this.oldAgeArchivesAlterDTO.getAae007());
/*  52 */     newAc60.setAae008(this.oldAgeArchivesAlterDTO.getAae008());
/*  53 */     newAc60.setAae010(this.oldAgeArchivesAlterDTO.getAae010());
/*  54 */     newAc60.setEab009(this.oldAgeArchivesAlterDTO.getEab009());
/*     */     
/*  56 */     List<ArchivesAlterDetailDTO> ac60Items = ArchivesAlterEventBS.propertyCompare(oldAc60, 
/*  57 */         newAc60, "Ac60");
/*  58 */     for (int i = 0; i < ac60Items.size(); i++) {
/*  59 */       ((ArchivesAlterDetailDTO)ac60Items.get(i)).setAaz308(this.oldAgeArchivesAlterDTO.getAaz308());
/*     */     }
/*  61 */     if (ac60Items.isEmpty()) {
/*  62 */       throw new AppException("璇ヤ汉鐨勬。妗堜俊鎭病鏈夋洿鏀?);
/*     */     }
/*  64 */     return ac60Items;
/*     */   }
/*     */   
/*     */   public List<EnterpriseImportDTO> checkInfoIsRight(List<EnterpriseImportDTO> items, Long aaz001) {
/*  68 */     HBSession session = HBUtil.getHBSession();
/*  69 */     for (EnterpriseImportDTO dto : items) {
/*  70 */       if (dto.getAae135() == null || dto.getAae135().equals("") || dto.getAac003() == null || dto.getAac003().equals("")) {
/*  71 */         dto.setFlag("0");
/*  72 */         dto.setErrorMessage("瀵煎叆淇℃伅涓嶅畬鏁?); continue;
/*     */       } 
/*  74 */       StringBuffer sb = new StringBuffer("from Ac01 a where  a.aac003=:aac003 and a.aae135=:aae135");
/*  75 */       String hql = sb.toString();
/*  76 */       Query query = session.createQuery(hql);
/*     */       
/*  78 */       query.setString("aac003", dto.getAac003());
/*  79 */       query.setString("aae135", dto.getAae135());
/*  80 */       List<Ac01> list_ac01 = query.list();
/*  81 */       if (list_ac01 == null || list_ac01.isEmpty()) {
/*  82 */         dto.setFlag("0");
/*  83 */         dto.setErrorMessage("鍩虹妗ｆ淇℃伅涓嶅瓨鍦?); continue;
/*     */       } 
/*  85 */       dto.setAac001(((Ac01)list_ac01.get(0)).getAac001());
/*  86 */       String hql_ac60_1 = "from Ac60 a where a.id.aac001=:aac001 and a.aaz001=:aaz001";
/*  87 */       Query query_ac60_1 = session.createQuery(hql_ac60_1);
/*  88 */       query_ac60_1.setLong("aac001", dto.getAac001().longValue());
/*  89 */       query_ac60_1.setLong("aaz001", aaz001.longValue());
/*  90 */       List<Ac60> list_ac60_1 = query_ac60_1.list();
/*  91 */       if (list_ac60_1.isEmpty()) {
/*  92 */         dto.setFlag("0");
/*  93 */         dto.setErrorMessage("璇ュ崟浣嶄笅鏃犺浜哄憳淇℃伅"); continue;
/*     */       } 
/*  95 */       StringBuffer sb1 = new StringBuffer("from Ic10 b where b.id.aac001=:aac001 and b.id.aae140 in ('10','13','16') ");
/*  96 */       String hql1 = sb1.toString();
/*  97 */       Query query1 = session.createQuery(hql1);
/*  98 */       query1.setLong("aac001", ((Ac01)list_ac01.get(0)).getAac001().longValue());
/*  99 */       List<Ic10> list_ic10 = query1.list();
/* 100 */       if (list_ic10 == null || list_ic10.isEmpty()) {
/* 101 */         dto.setFlag("0");
/* 102 */         dto.setErrorMessage("閫€浼戜汉鍛樺熀纭€妗ｆ淇℃伅涓嶅瓨鍦?); continue;
/* 103 */       }  if (list_ic10.size() > 1) {
/* 104 */         dto.setFlag("0");
/* 105 */         dto.setErrorMessage("閫€浼戜汉鍛樺熀纭€妗ｆ瀛樺湪澶氭潯璁板綍"); continue;
/*     */       } 
/* 107 */       dto.setAac001(((Ac01)list_ac01.get(0)).getAac001());
/* 108 */       String hql_ac60 = "from Ac60 a where a.id.aac001=:aac001 and a.aae116='0' and a.id.eae003 in ('10','13','16') ";
/* 109 */       Query query_ac60 = session.createQuery(hql_ac60);
/* 110 */       query_ac60.setLong("aac001", dto.getAac001().longValue());
/* 111 */       List<Ac60> list_ac60 = query_ac60.list();
/*     */ 
/*     */       
/* 114 */       String hql_ab52 = "from Ab52 a where a.aae008=:aae008";
/* 115 */       Query query_ab52 = session.createQuery(hql_ab52);
/* 116 */       query_ab52.setString("aae008", dto.getAae008());
/* 117 */       List<Ab52> list_ab52 = query_ab52.list();
/*     */ 
/*     */       
/* 120 */       if (list_ac60.isEmpty()) {
/* 121 */         dto.setFlag("0");
/* 122 */         dto.setErrorMessage("寰呴亣鍙戞斁妗ｆ淇℃伅涓嶅瓨鍦?); continue;
/* 123 */       }  if (list_ac60.size() > 1) {
/* 124 */         dto.setFlag("0");
/* 125 */         dto.setErrorMessage("寰呴亣鍙戞斁妗ｆ淇℃伅瀛樺湪澶氭潯璁板綍"); continue;
/* 126 */       }  if (((Ac60)list_ac60.get(0)).getAae010() != null && !((Ac60)list_ac60.get(0)).getAae010().trim().equals("")) {
/* 127 */         dto.setFlag("0");
/* 128 */         dto.setErrorMessage("璇ヤ汉鍛橀摱琛屽笎鍙峰凡瀛樺湪"); continue;
/* 129 */       }  if (list_ab52.isEmpty()) {
/* 130 */         dto.setFlag("0");
/* 131 */         dto.setErrorMessage("璇ヤ汉鍛橀摱琛岃鍙峰嚭閿?); continue;
/*     */       } 
/* 133 */       dto.setFlag("1");
/* 134 */       dto.setAae008(((Ab52)list_ab52.get(0)).getAae008());
/* 135 */       dto.setAaz159(((Ac60)list_ac60.get(0)).getAaz159());
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 142 */     return items;
/*     */   }
/*     */   
/*     */   public void audit() throws AppException {
/* 146 */     HBSession sess = HBUtil.getHBSession();
/* 147 */     ArchivesAlterDTO archivesAlterDTO = getArchivesAlterDTO();
/* 148 */     Query ac60Query = 
/* 149 */       HBUtil.getHBSession()
/* 150 */       .createQuery(
/* 151 */         " from Ac60 t where t.id.aac001=:aac001 and t.id.eae003 in('13','11','16','10')");
/* 152 */     ac60Query.setLong("aac001", archivesAlterDTO.getAac001().longValue());
/* 153 */     Ac60 oldAc60 = ac60Query.list().get(0);
/*     */     
/* 155 */     setNewValue(oldAc60, "AC60");
/* 156 */     sess.update(oldAc60);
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
/*     */   public EnterpriseImportDTO checkAccountInfo(EnterpriseImportDTO dto) throws AppException {
/* 200 */     HBSession session = HBUtil.getHBSession();
/* 201 */     String hql = "from Ac01 a where a.eac001=:eac001";
/* 202 */     Query query = session.createQuery(hql);
/* 203 */     query.setString("eac001", dto.getEac001());
/* 204 */     List<Ac01> list = query.list();
/* 205 */     if (list.isEmpty()) {
/* 206 */       throw new AppException("鍩虹妗ｆ鏈壘鍒扳€? + dto.getEac001() + "鈥?鈥? + 
/* 207 */           dto.getAac003() + "鈥濈殑淇℃伅锛?);
/*     */     }
/* 209 */     dto.setAac001(((Ac01)list.get(0)).getAac001());
/* 210 */     return dto;
/*     */   }
/*     */   
/*     */   public List<EnterpriseImportDTO> findperson(Long aaz001) throws AppException {
/* 214 */     HBSession sess = HBUtil.getHBSession();
/* 215 */     CommonQueryBS query = new CommonQueryBS();
/* 216 */     query.setConnection(sess.connection());
/*     */     
/* 218 */     SysCal syscal = new SysCal();
/* 219 */     Long temp_date = syscal.getPyym();
/* 220 */     String sql = " select   ac60.eab009,ac01.aac001,ac01.aae135,ac01.eac001,ac01.aac003,ac60.aae010 ,ac01.aae005 ,ac01.aae006,ac01.aae007,(select eaz073 from ab52 where ab52.aae008=ac60.aae008) aae008 from ic09 , ac01  ,ac60 where ac01.aac001=ac01.aac001 and ac01.aac001=ac60.aac001 and ac60.aae010 is null and ac60.aaz001=" + aaz001 + " and ic09.aac001=ac01.aac001 and   ac60.eae003 in ('10')  and ac60.eae003=ic09.aae140    and   ic09.aae002=" + temp_date + " order by ac01.eac001 ";
/* 221 */     query.setQuerySQL(sql);
/* 222 */     Vector<?> vector = query.query();
/* 223 */     Iterator<?> iterator = vector.iterator();
/* 224 */     List<EnterpriseImportDTO> list = new ArrayList<EnterpriseImportDTO>();
/* 225 */     while (iterator.hasNext()) {
/* 226 */       HashMap tmp = (HashMap)iterator.next();
/* 227 */       EnterpriseImportDTO dto = new EnterpriseImportDTO();
/* 228 */       CopyIgnoreProperty.copyHashMap(tmp, dto);
/* 229 */       list.add(dto);
/*     */     } 
/* 231 */     return list;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\oldage\bs\EnterpriseImportBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
