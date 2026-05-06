/*     */ package WEB.com.insigma.siis.local.business.archivesmgmt.cardmgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.comm.CommQueryBS;
/*     */ import com.insigma.odin.framework.comm.query.PageQueryData;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.cardmgmt.bs.CardDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.entity.XxCzrkxp;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.common.search.SearchDTO;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Vector;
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
/*     */ public class PhotoBS
/*     */   extends BSSupport
/*     */ {
/*     */   public PageQueryData getPhotoInfoByAaz001(SearchDTO searchDTO, Long aaz001, String aab019, String aaz001_beg, String aaz001_end) throws AppException {
/*  36 */     String sql = null;
/*  37 */     if (searchDTO.getSearchText().equalsIgnoreCase("noall") && aab019 != null && aab019.equalsIgnoreCase("10")) {
/*  38 */       sql = "select g.aaz001,e.eab001,e.aab019,h.aae044,h.aae006,(select count(j.aac001) from ac20 j where j.aae140 in ('10','11') and j.aac031 ='1' and j.aaz001=g.aaz001) as allpersonamount,count(g.aac001) as personphoto from (select distinct a.aac001,a.aaz001 from ac20 a,ac01 b where a.aae140 in ('10','11') and a.aac031 ='1' and a.aac001=b.aac001 and not exists (select 1 from ac02 where aae140='20' and aac008='1' and aac001= b.aac001)minus select distinct a.aac001,a.aaz001 from ac20 a,ac01 b,xx_czrkxp c where a.aae140 in ('10','11','20') and a.aac031 in ('1','4') and a.aac001=b.aac001 and b.aae135=c.czrkgmsfhm) g,ab01 e,ae10 h where g.aaz001=e.aaz001 and g.aaz001=h.aaz001 ";
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  46 */     if (searchDTO.getSearchText().equalsIgnoreCase("noall") && aab019 != null && !aab019.equalsIgnoreCase("10")) {
/*  47 */       sql = "select g.aaz001,e.eab001,e.aab019,h.aae044,h.aae006,(select count(j.aac001) from ac20 j where j.aae140 in ('10','11','20') and j.aac031 in ('1','4') and j.aaz001=g.aaz001) as allpersonamount,count(g.aac001) as personphoto from (select distinct a.aac001,a.aaz001 from ac20 a,ac01 b where a.aae140 in ('10','11','20') and a.aac031 in ('1','4') and a.aac001=b.aac001 minus select distinct a.aac001,a.aaz001 from ac20 a,ac01 b,xx_czrkxp c where a.aae140 in ('10','11','20') and a.aac031 in ('1','4') and a.aac001=b.aac001 and b.aae135=c.czrkgmsfhm) g,ab01 e,ae10 h where g.aaz001=e.aaz001 and g.aaz001=h.aaz001 ";
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  55 */     if (searchDTO.getSearchText().equalsIgnoreCase("havesocietynosecond")) {
/*  56 */       sql = "select g.aaz001,e.eab001,e.aab019,h.aae044,h.aae006,(select count(j.aac001) from ac20 j where j.aae140='20' and j.aac031 in ('1','4') and j.aaz001=g.aaz001) as allpersonamount,count(g.aac001) as personphoto from (select distinct a.aac001,a.aaz001 from ac20 a,ac01 b,xx_czrkxp c where a.aae140='20' and a.aac031 in ('1','4') and a.aac001=b.aac001 and b.aae135=c.czrkgmsfhm and c.czrk2dxpbj='1' and not exists (select 1 from xx_czrkxp d where d.czrkgmsfhm=b.aae135 and d.czrk2dxpbj='2') )  g,ab01 e,ae10 h where g.aaz001=e.aaz001 and g.aaz001=h.aaz001 ";
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*  61 */     if (searchDTO.getSearchText().equalsIgnoreCase("havesecondnosociety")) {
/*  62 */       sql = "select g.aaz001,e.eab001,e.aab019,h.aae044,h.aae006,(select count(j.aac001) from ac20 j where j.aae140='20' and j.aac031 in ('1','4') and j.aaz001=g.aaz001) as allpersonamount,count(g.aac001) as personphoto from (select distinct a.aac001,a.aaz001 from ac20 a,ac01 b,xx_czrkxp c where a.aae140='20' and a.aac031 in ('1','4') and a.aac001=b.aac001 and b.aae135=c.czrkgmsfhm and c.czrk2dxpbj='2' and not exists (select 1 from xx_czrkxp d where d.czrkgmsfhm=b.aae135 and d.czrk2dxpbj='1') ) g,ab01 e,ae10 h where g.aaz001=e.aaz001 and g.aaz001=h.aaz001 ";
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*  67 */     if (searchDTO.getSearchText().equalsIgnoreCase("allhave")) {
/*  68 */       sql = "select g.aaz001,e.eab001,e.aab019,h.aae044,h.aae006,(select count(j.aac001) from ac20 j where j.aae140='20' and j.aac031 in ('1','4') and j.aaz001=g.aaz001) as allpersonamount,count(g.aac001) as personphoto from (select distinct a.aac001,a.aaz001 from ac20 a,ac01 b,xx_czrkxp c where a.aae140='20' and a.aac031 in ('1','4') and a.aac001=b.aac001 and b.aae135=c.czrkgmsfhm and c.czrk2dxpbj='1' and  exists (select 1 from xx_czrkxp d where d.czrkgmsfhm=b.aae135 and d.czrk2dxpbj='2') ) g,ab01 e,ae10 h where g.aaz001=e.aaz001 and g.aaz001=h.aaz001 ";
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*  73 */     if (aaz001 != null && !aaz001.toString().equalsIgnoreCase("null")) {
/*  74 */       sql = String.valueOf(sql) + " and g.aaz001=" + aaz001;
/*     */     }
/*     */     
/*  77 */     if (aab019 != null && !aab019.equalsIgnoreCase("")) {
/*  78 */       sql = String.valueOf(sql) + " and e.aab019='" + aab019 + "'";
/*     */     }
/*     */     
/*  81 */     if (aaz001_beg != null && !aaz001_beg.equalsIgnoreCase("")) {
/*  82 */       sql = String.valueOf(sql) + " and g.aaz001 >=" + Long.valueOf(aaz001_beg);
/*     */     }
/*     */     
/*  85 */     if (aaz001_end != null && !aaz001_end.equalsIgnoreCase("")) {
/*  86 */       sql = String.valueOf(sql) + " and g.aaz001 <=" + Long.valueOf(aaz001_end);
/*     */     }
/*     */     
/*  89 */     sql = String.valueOf(sql) + " group by g.aaz001,e.eab001,e.aab019,h.aae044,h.aae006 order by g.aaz001 asc";
/*     */     
/*  91 */     CommQueryBS bs = new CommQueryBS();
/*  92 */     return bs.query(sql, "SQL", (Integer.valueOf(searchDTO.getStart()) == null) ? 0 : searchDTO.getStart(), searchDTO.getLimit());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void deletePhoto(Long czrkxpid) throws AppException {
/* 102 */     HBSession sess = HBUtil.getHBSession();
/* 103 */     XxCzrkxp xp = (XxCzrkxp)sess.load(XxCzrkxp.class, czrkxpid);
/* 104 */     if (xp.getCzrkxpid() != null) {
/* 105 */       sess.delete(xp);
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
/*     */   public List<CardDTO> queryMadeCardInfo(String eab001, String aae135, String eac052, String eac116, Boolean flag1, Boolean flag2) throws AppException {
/* 121 */     HBSession session = HBUtil.getHBSession();
/* 122 */     CommonQueryBS query = new CommonQueryBS();
/* 123 */     query.setConnection(session.connection());
/* 124 */     List<CardDTO> list = new ArrayList<CardDTO>();
/* 125 */     String sql = null;
/* 126 */     if (!flag1.booleanValue() && flag2.booleanValue()) {
/* 127 */       sql = "Select Distinct a.aac001,a.eab001,c.aae044,a.aae135,a.aac003,a.aac004,a.eac115,a.eac116,a.eac051,a.eac052 From acc1 a,ab01 b,ae10 c Where a.eab001=b.eab001 And c.aaz001=b.aaz001 and  Exists (Select 1 From xx_czrkxp d Where d.czrkgmsfhm=a.aae135)";
/*     */     }
/* 129 */     else if (flag1.booleanValue() && !flag2.booleanValue()) {
/* 130 */       sql = "Select Distinct a.aac001,a.eab001,c.aae044,a.aae135,a.aac003,a.aac004,a.eac115,a.eac116,a.eac051,a.eac052 From acc1 a,ab01 b,ae10 c Where a.eab001=b.eab001 And c.aaz001=b.aaz001 and not Exists (Select 1 From xx_czrkxp d Where d.czrkgmsfhm=a.aae135)";
/*     */     } 
/*     */     
/* 133 */     if (eab001 != null && !eab001.equalsIgnoreCase("")) {
/* 134 */       sql = String.valueOf(sql) + " and a.eab001='" + eab001 + "'";
/*     */     }
/* 136 */     if (aae135 != null && !aae135.equalsIgnoreCase("")) {
/* 137 */       sql = String.valueOf(sql) + " and a.aae135='" + aae135 + "'";
/*     */     }
/* 139 */     if (eac052 != null && !eac052.equalsIgnoreCase("")) {
/* 140 */       sql = String.valueOf(sql) + " and a.eac052='" + eac052 + "'";
/*     */     }
/* 142 */     if (eac116 != null && !eac116.equalsIgnoreCase("")) {
/* 143 */       sql = String.valueOf(sql) + " and a.eac116='" + eac116 + "'";
/*     */     }
/* 145 */     query.setQuerySQL(sql);
/* 146 */     Vector<?> vector = query.query();
/* 147 */     Iterator<?> iterator = vector.iterator();
/* 148 */     if (iterator.hasNext()) {
/* 149 */       while (iterator.hasNext()) {
/* 150 */         CardDTO dto = new CardDTO();
/* 151 */         HashMap tmp = (HashMap)iterator.next();
/* 152 */         CopyIgnoreProperty.copyHashMap(tmp, dto);
/* 153 */         list.add(dto);
/*     */       } 
/*     */     }
/* 156 */     return list;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\archivesmgmt\cardmgmt\bs\PhotoBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
