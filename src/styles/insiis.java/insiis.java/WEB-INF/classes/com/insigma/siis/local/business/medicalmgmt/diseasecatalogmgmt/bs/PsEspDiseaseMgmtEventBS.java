/*     */ package WEB.com.insigma.siis.local.business.medicalmgmt.diseasecatalogmgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.medicalmgmt.diseasecatalogmgmt.bs.EspDiseaseCatalogDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.diseasecatalogmgmt.bs.ItemListDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.diseasecatalogmgmt.entity.Ka17;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.entity.Kc41;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.entity.Kc49;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalorganizationmgmt.bs.OrgInstitusectionDTO;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.KeyAndValueDTO;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import net.sf.json.JSONArray;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class PsEspDiseaseMgmtEventBS
/*     */   extends BSSupport
/*     */ {
/*     */   public ItemListDTO checkPeople(Long aac001) throws AppException {
/*  40 */     HBSession session = HBUtil.getHBSession();
/*  41 */     ItemListDTO ilDTO = new ItemListDTO();
/*  42 */     List<Kc41> kc41List = session.createQuery("from Kc41 a where a.aae016='1' and (a.aka083='33' or a.aka083='34') and a.aac001=:aac001").setLong("aac001", aac001.longValue()).list();
/*  43 */     if (kc41List.size() <= 0) {
/*  44 */       ilDTO.setBiaoji("-1");
/*     */     } else {
/*  46 */       ilDTO.setBiaoji("0");
/*     */     } 
/*  48 */     return ilDTO;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<KeyAndValueDTO> getAka035KeyAndValue(OrgInstitusectionDTO oiDTO) throws AppException {
/*  58 */     HBSession sess = HBUtil.getHBSession();
/*  59 */     Iterator<?> iterator = sess
/*  60 */       .createQuery("select distinct a.aka120,b.eke070 from Kc47 a,Ka08 b where a.aka120=b.aka035 and a.aac001=" + oiDTO.getAac001()).iterate();
/*  61 */     List<KeyAndValueDTO> keyLst = new ArrayList<KeyAndValueDTO>();
/*  62 */     while (iterator.hasNext()) {
/*     */       
/*  64 */       Object[] tmp = (Object[])iterator.next();
/*  65 */       String aka035 = (String)tmp[0];
/*  66 */       String eke070 = (String)tmp[1];
/*  67 */       KeyAndValueDTO dto = new KeyAndValueDTO();
/*  68 */       dto.setKey(aka035);
/*  69 */       dto.setValue(eke070);
/*  70 */       keyLst.add(dto);
/*     */     } 
/*  72 */     return keyLst;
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
/*     */   public ItemListDTO getInfo(EspDiseaseCatalogDTO edcDTO) throws AppException {
/*  84 */     StringBuffer sql = new StringBuffer();
/*  85 */     StringBuffer sql1 = new StringBuffer();
/*  86 */     HBSession sess = HBUtil.getHBSession();
/*     */ 
/*     */     
/*  89 */     sql.append("select b.ake002,c.eke070,a.aae030, a.aae031,a.aka057,a.aka053,a.eke006,a.aae100,a.ekz016 from Kc49 a ,Ka02 b,Ka08 c where a.aaz231=b.aaz231 and a.aka120=c.aka035 and a.aae100='1'");
/*  90 */     if (!edcDTO.getAka035().equals("")) {
/*  91 */       sql.append(" and a.aka120='" + edcDTO.getAka035() + "'");
/*     */     }
/*  93 */     if (edcDTO.getAac001() != null) {
/*  94 */       sql.append(" and a.aac001=" + edcDTO.getAac001());
/*     */     }
/*     */ 
/*     */     
/*  98 */     sql1.append("select b.ake002,c.eke070,a.aae030, a.aae031,a.aka057,a.aka053,a.eke006,a.aae100,a.ekz016 from Kc49 a ,Ka03 b,Ka08 c where a.aaz231=b.aaz231 and a.aka120=c.aka035 and a.aae100='1'");
/*     */     
/* 100 */     if (!edcDTO.getAka035().equals("")) {
/* 101 */       sql1.append(" and a.aka120='" + edcDTO.getAka035() + "'");
/*     */     }
/* 103 */     if (edcDTO.getAac001() != null) {
/* 104 */       sql1.append(" and a.aac001=" + edcDTO.getAac001());
/*     */     }
/* 106 */     Query query = sess.createQuery(sql.toString());
/* 107 */     Query query1 = sess.createQuery(sql1.toString());
/* 108 */     List<?> queryList = query.list();
/* 109 */     List<?> query1List = query1.list();
/* 110 */     ItemListDTO ilDTO = new ItemListDTO();
/* 111 */     ilDTO.setQueryList_yp(queryList);
/* 112 */     ilDTO.setQueryList_zl(query1List);
/* 113 */     return ilDTO;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ItemListDTO queryInfo(EspDiseaseCatalogDTO edcDTO) throws AppException {
/* 124 */     StringBuffer sql = new StringBuffer();
/* 125 */     StringBuffer sql1 = new StringBuffer();
/* 126 */     HBSession sess = HBUtil.getHBSession();
/* 127 */     sql.append("select a.ake003,a.ake001,a.ake002, a.aka052,a.aka065,a.aae100,b.aka057,b.aka053,b.eke006,b.aaz231,a.aae030,a.aae031 from Ka02 a ,Ka21 b where not exists(from Kc49 t2 where a.aaz231=t2.aaz231 and t2.aae100='1' and t2.aka120='" + edcDTO.getAka035() + "' and t2.aac001=" + edcDTO.getAac001() + ") and a.aaz231=b.aaz231 and b.eka018='10' ");
/* 128 */     if (!edcDTO.getAke003().equals("")) {
/* 129 */       sql.append(" and a.ake003='" + edcDTO.getAke003() + "'");
/*     */     }
/* 131 */     if (!edcDTO.getAke001().equals("")) {
/* 132 */       sql.append(" and a.ake001='" + edcDTO.getAke001() + "'");
/*     */     }
/* 134 */     if (!edcDTO.getAke002().equals("")) {
/* 135 */       sql.append(" and a.ake002 like '%" + edcDTO.getAke002() + "%'");
/*     */     }
/* 137 */     if (!edcDTO.getAka020().equals("")) {
/* 138 */       sql.append(" and a.aka020 like '%" + edcDTO.getAka020().toUpperCase() + "%'");
/*     */     }
/* 140 */     if (!edcDTO.getAka021().equals("")) {
/* 141 */       sql.append(" and a.aka021 like '%" + edcDTO.getAka021().toUpperCase() + "%'");
/*     */     }
/* 143 */     if (edcDTO.getFlag().equals("0")) {
/* 144 */       sql.append(" and a.aka032='0' ");
/*     */     }
/* 146 */     if (edcDTO.getFlag().equals("1")) {
/* 147 */       sql.append("and a.aka032='1'");
/*     */     }
/*     */     
/* 150 */     sql1.append("select c.ake003,c.ake001,c.ake002, c.aka052,c.aka065,c.aae100,d.aka057,d.aka053,d.eke006,d.aaz231,c.aae030,c.aae031 from Ka03 c ,Ka21 d where not exists(from Kc49 t2 where c.aaz231=t2.aaz231 and t2.aae100='1' and t2.aka120='" + edcDTO.getAka035() + "' and t2.aac001=" + edcDTO.getAac001() + ") and c.aaz231=d.aaz231 and d.eka018='10' ");
/* 151 */     if (!edcDTO.getAke003().equals("")) {
/* 152 */       sql1.append(" and c.ake003='" + edcDTO.getAke003() + "'");
/*     */     }
/* 154 */     if (!edcDTO.getAke001().equals("")) {
/* 155 */       sql1.append(" and c.ake001='" + edcDTO.getAke001() + "'");
/*     */     }
/*     */     
/* 158 */     if (!edcDTO.getAke002().equals("")) {
/* 159 */       sql1.append(" and c.ake002 like '%" + edcDTO.getAke002() + "%'");
/*     */     }
/* 161 */     if (!edcDTO.getAka020().equals("")) {
/* 162 */       sql1.append(" and c.aka020 like '%" + edcDTO.getAka020().toUpperCase() + "%'");
/*     */     }
/* 164 */     if (!edcDTO.getAka021().equals("")) {
/* 165 */       sql1.append(" and c.aka021 like '%" + edcDTO.getAka021().toUpperCase() + "%'");
/*     */     }
/* 167 */     if (edcDTO.getFlag().equals("0")) {
/* 168 */       sql1.append(" and c.aka032='0' ");
/*     */     }
/* 170 */     if (edcDTO.getFlag().equals("1")) {
/* 171 */       sql1.append("and c.aka032='1'");
/*     */     }
/*     */ 
/*     */ 
/*     */     
/* 176 */     Query query = sess.createQuery(sql.toString());
/* 177 */     Query query1 = sess.createQuery(sql1.toString());
/* 178 */     List<?> queryList = query.list();
/* 179 */     List<?> query1List = query1.list();
/* 180 */     ItemListDTO ilDTO = new ItemListDTO();
/* 181 */     ilDTO.setQueryList_yp(queryList);
/* 182 */     ilDTO.setQueryList_zl(query1List);
/* 183 */     return ilDTO;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object save(ItemListDTO ilDTO) throws AppException {
/* 193 */     JSONArray jList = JSONArray.fromObject(ilDTO.getGrid1Data());
/* 194 */     JSONArray jList1 = JSONArray.fromObject(ilDTO.getGrid2Data());
/* 195 */     HBSession sess = HBUtil.getHBSession();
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
/* 230 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object doAdd(EspDiseaseCatalogDTO edcDTO) throws AppException {
/* 240 */     HBSession sess = HBUtil.getHBSession();
/* 241 */     List<Ka17> ka17List = sess.createQuery("from Ka17 a where not exists(from Kc49 t2 where a.aaz231=t2.aaz231 and t2.aae100='1' and t2.aka120='" + edcDTO.getAka035() + "' and t2.aac001=" + edcDTO.getAac001() + ") and a.aae100='1' and a.aka120='" + edcDTO.getAka035() + "'").list();
/* 242 */     for (int i = 0; i < ka17List.size(); i++) {
/* 243 */       Ka17 ka17 = ka17List.get(i);
/* 244 */       Kc49 kc49 = new Kc49();
/* 245 */       CopyIgnoreProperty.copy(ka17, kc49);
/*     */       
/* 247 */       kc49.setAac001(edcDTO.getAac001());
/* 248 */       sess.save(kc49);
/*     */     } 
/* 250 */     return null;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\diseasecatalogmgmt\bs\PsEspDiseaseMgmtEventBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
