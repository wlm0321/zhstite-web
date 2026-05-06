/*     */ package WEB.com.insigma.siis.local.business.oldage.bs;
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.ArchivesAlterDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.ArchivesAlterDetailDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.ArchivesAlterEventBS;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.oldage.bs.ImportNewBasicDTO;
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
/*     */ public class ImportNewBasicBS extends ArchivesAlterEventBS {
/*     */   private OldAgeArchivesAlterDTO oldAgeArchivesAlterDTO;
/*     */   
/*     */   public OldAgeArchivesAlterDTO getOldAgeArchivesAlterDTO() {
/*  28 */     return this.oldAgeArchivesAlterDTO;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setOldAgeArchivesAlterDTO(OldAgeArchivesAlterDTO oldAgeArchivesAlterDTO) {
/*  33 */     this.oldAgeArchivesAlterDTO = oldAgeArchivesAlterDTO;
/*     */   }
/*     */   
/*     */   public List<ArchivesAlterDetailDTO> compare() throws AppException {
/*  37 */     Query ac60Query = HBUtil.getHBSession().createQuery(" from Ac60 t where t.id.aac001=:aac001 and t.id.eae003 in('10','11','13','16')");
/*  38 */     ac60Query.setLong("aac001", this.oldAgeArchivesAlterDTO.getAac001().longValue());
/*  39 */     Ac60 oldAc60 = ac60Query.list().get(0);
/*  40 */     Ac60 newAc60 = new Ac60();
/*  41 */     BeanUtil.propertyCopy(oldAc60, newAc60);
/*     */ 
/*     */ 
/*     */     
/*  45 */     newAc60.setAae005(this.oldAgeArchivesAlterDTO.getAae005());
/*  46 */     newAc60.setAae006(this.oldAgeArchivesAlterDTO.getAae006());
/*  47 */     newAc60.setAae007(this.oldAgeArchivesAlterDTO.getAae007());
/*  48 */     newAc60.setEab009(this.oldAgeArchivesAlterDTO.getEab009());
/*     */     
/*  50 */     List<ArchivesAlterDetailDTO> ac60Items = ArchivesAlterEventBS.propertyCompare(oldAc60, 
/*  51 */         newAc60, "Ac60");
/*  52 */     for (int i = 0; i < ac60Items.size(); i++) {
/*  53 */       ((ArchivesAlterDetailDTO)ac60Items.get(i)).setAaz308(this.oldAgeArchivesAlterDTO.getAaz308());
/*     */     }
/*  55 */     if (ac60Items.isEmpty()) {
/*  56 */       throw new AppException("璇ヤ汉鐨勬。妗堜俊鎭病鏈夋洿鏀?);
/*     */     }
/*  58 */     return ac60Items;
/*     */   }
/*     */ 
/*     */   
/*     */   public List<ImportNewBasicDTO> checkInfoIsRight(List<ImportNewBasicDTO> items, Long aaz001) {
/*  63 */     HBSession session = HBUtil.getHBSession();
/*  64 */     for (ImportNewBasicDTO dto : items) {
/*  65 */       if (dto.getAae135() == null || dto.getAae135().equals("") || dto.getAac003() == null || dto.getAac003().equals("")) {
/*  66 */         dto.setFlag("0");
/*  67 */         dto.setErrorMessage("瀵煎叆淇℃伅涓嶅畬鏁?); continue;
/*     */       } 
/*  69 */       StringBuffer sb = new StringBuffer("from Ac01 a where  a.aac003=:aac003 and a.aae135=:aae135");
/*  70 */       String hql = sb.toString();
/*  71 */       Query query = session.createQuery(hql);
/*     */       
/*  73 */       query.setString("aac003", dto.getAac003());
/*  74 */       query.setString("aae135", dto.getAae135());
/*  75 */       List<Ac01> list_ac01 = query.list();
/*  76 */       if (list_ac01 == null || list_ac01.isEmpty()) {
/*  77 */         dto.setFlag("0");
/*  78 */         dto.setErrorMessage("鍩虹妗ｆ淇℃伅涓嶅瓨鍦?); continue;
/*     */       } 
/*  80 */       dto.setAac001(((Ac01)list_ac01.get(0)).getAac001());
/*  81 */       String hql_ac60_1 = "from Ac60 a where a.id.aac001=:aac001 and a.aaz001=:aaz001";
/*  82 */       Query query_ac60_1 = session.createQuery(hql_ac60_1);
/*  83 */       query_ac60_1.setLong("aac001", dto.getAac001().longValue());
/*  84 */       query_ac60_1.setLong("aaz001", aaz001.longValue());
/*  85 */       List<Ac60> list_ac60_1 = query_ac60_1.list();
/*  86 */       if (list_ac60_1.isEmpty()) {
/*  87 */         dto.setFlag("0");
/*  88 */         dto.setErrorMessage("璇ュ崟浣嶄笅鏃犺浜哄憳淇℃伅"); continue;
/*     */       } 
/*  90 */       StringBuffer sb1 = new StringBuffer("from Ic10 b where b.id.aac001=:aac001 and b.id.aae140 in ('10','13','16') ");
/*  91 */       String hql1 = sb1.toString();
/*  92 */       Query query1 = session.createQuery(hql1);
/*  93 */       query1.setLong("aac001", ((Ac01)list_ac01.get(0)).getAac001().longValue());
/*  94 */       List<Ic10> list_ic10 = query1.list();
/*  95 */       if (list_ic10 == null || list_ic10.isEmpty()) {
/*  96 */         dto.setFlag("0");
/*  97 */         dto.setErrorMessage("閫€浼戜汉鍛樺熀纭€妗ｆ淇℃伅涓嶅瓨鍦?); continue;
/*  98 */       }  if (list_ic10.size() > 1) {
/*  99 */         dto.setFlag("0");
/* 100 */         dto.setErrorMessage("閫€浼戜汉鍛樺熀纭€妗ｆ瀛樺湪澶氭潯璁板綍"); continue;
/*     */       } 
/* 102 */       dto.setAac001(((Ac01)list_ac01.get(0)).getAac001());
/* 103 */       String hql_ac60 = "from Ac60 a where a.id.aac001=:aac001 and a.aae116='0' and a.id.eae003 in ('10','13','16') ";
/* 104 */       Query query_ac60 = session.createQuery(hql_ac60);
/* 105 */       query_ac60.setLong("aac001", dto.getAac001().longValue());
/* 106 */       List<Ac60> list_ac60 = query_ac60.list();
/*     */ 
/*     */       
/* 109 */       String hql_ab52 = "from Ab52 a where a.aae008=:aae008";
/* 110 */       Query query_ab52 = session.createQuery(hql_ab52);
/* 111 */       query_ab52.setString("aae008", dto.getAae008());
/*     */ 
/*     */ 
/*     */       
/* 115 */       if (list_ac60.isEmpty()) {
/* 116 */         dto.setFlag("0");
/* 117 */         dto.setErrorMessage("寰呴亣鍙戞斁妗ｆ淇℃伅涓嶅瓨鍦?); continue;
/* 118 */       }  if (list_ac60.size() > 1) {
/* 119 */         dto.setFlag("0");
/* 120 */         dto.setErrorMessage("寰呴亣鍙戞斁妗ｆ淇℃伅瀛樺湪澶氭潯璁板綍");
/*     */         continue;
/*     */       } 
/* 123 */       dto.setFlag("1");
/* 124 */       dto.setAaz159(((Ac60)list_ac60.get(0)).getAaz159());
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 131 */     return items;
/*     */   }
/*     */   
/*     */   public void audit() throws AppException {
/* 135 */     HBSession sess = HBUtil.getHBSession();
/* 136 */     ArchivesAlterDTO archivesAlterDTO = getArchivesAlterDTO();
/* 137 */     Query ac60Query = 
/* 138 */       HBUtil.getHBSession()
/* 139 */       .createQuery(
/* 140 */         " from Ac60 t where t.id.aac001=:aac001 and t.id.eae003 in('13','11','16','10')");
/* 141 */     ac60Query.setLong("aac001", archivesAlterDTO.getAac001().longValue());
/* 142 */     Ac60 oldAc60 = ac60Query.list().get(0);
/*     */     
/* 144 */     setNewValue(oldAc60, "AC60");
/* 145 */     sess.update(oldAc60);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public ImportNewBasicDTO checkAccountInfo(ImportNewBasicDTO dto) throws AppException {
/* 151 */     HBSession session = HBUtil.getHBSession();
/* 152 */     String hql = "from Ac01 a where a.eac001=:eac001";
/* 153 */     Query query = session.createQuery(hql);
/* 154 */     query.setString("eac001", dto.getEac001());
/* 155 */     List<Ac01> list = query.list();
/* 156 */     if (list.isEmpty()) {
/* 157 */       throw new AppException("鍩虹妗ｆ鏈壘鍒扳€? + dto.getEac001() + "鈥?鈥? + 
/* 158 */           dto.getAac003() + "鈥濈殑淇℃伅锛?);
/*     */     }
/* 160 */     dto.setAac001(((Ac01)list.get(0)).getAac001());
/* 161 */     return dto;
/*     */   }
/*     */ 
/*     */   
/*     */   public List<ImportNewBasicDTO> findperson(Long aaz001) throws AppException {
/* 166 */     HBSession sess = HBUtil.getHBSession();
/* 167 */     CommonQueryBS query = new CommonQueryBS();
/* 168 */     query.setConnection(sess.connection());
/*     */     
/* 170 */     SysCal syscal = new SysCal();
/* 171 */     Long temp_date = syscal.getPyym();
/* 172 */     String sql = " select   ac60.eab009,ac01.aac001,ac01.aae135,ac01.eac001,ac01.aac003,ac60.aae010 ,ac01.aae005 ,ac01.aae006,ac01.aae007,(select eaz073 from ab52 where ab52.aae008=ac60.aae008) aae008 from ic09 , ac01  ,ac60 where ac01.aac001=ac01.aac001 and ac01.aac001=ac60.aac001 and ac60.aae010 is null and ac60.aaz001=" + aaz001 + " and ic09.aac001=ac01.aac001 and   ac60.eae003 in ('10')  and ac60.eae003=ic09.aae140    and   ic09.aae002=" + temp_date + " order by ac01.eac001 ";
/* 173 */     query.setQuerySQL(sql);
/* 174 */     Vector<?> vector = query.query();
/* 175 */     Iterator<?> iterator = vector.iterator();
/* 176 */     List<ImportNewBasicDTO> list = new ArrayList<ImportNewBasicDTO>();
/* 177 */     while (iterator.hasNext()) {
/* 178 */       HashMap tmp = (HashMap)iterator.next();
/* 179 */       ImportNewBasicDTO dto = new ImportNewBasicDTO();
/* 180 */       CopyIgnoreProperty.copyHashMap(tmp, dto);
/* 181 */       list.add(dto);
/*     */     } 
/* 183 */     return list;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\oldage\bs\ImportNewBasicBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
