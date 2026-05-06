<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%
	String ctxpath = request.getContextPath();
%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>Insert title here</title>
<odin:head/>
</head>
<body>
<odin:base>
<tags:BasicLandLessInfo/>
<script>
		      function doSave()
			  {
			      alert('按钮单击事件触发！');     
			  }
</script>
<table width="98%" align="center">
<tr><td>
<odin:groupBox title="待遇发放信息">
<table border="0" id="myform4" align="center" width="100%"  cellpadding="0" cellspacing="0" >
<odin:tabLayOut />
   <tr>
     <odin:dateEdit property="EAE003" label="应缴年月" required="false"/> 
     <odin:dateEdit property="TO" label="到" required="false" />
     <td><odin:button text="&nbsp查    找&nbsp" handler ="doSave" /></td>
   </tr>
</table>
</odin:groupBox> 
</td>
</tr>
</table>
<odin:tab id="tab" width="98%">
   <odin:tabModel>
       <odin:tabItem title="缴费信息" id="tab1"></odin:tabItem>
       <odin:tabItem title="账户信息" id="tab2" isLast="true"></odin:tabItem>
  </odin:tabModel>
     <odin:tabCont itemIndex="tab1">
      <table ><tr><td height="200" valign="top"><div id="gridDiv_grid2" ></div></td></tr></table>
   </odin:tabCont>  
   <odin:tabCont itemIndex="tab2">
      <table><tr><td height="200" valign="top"><div id="gridDiv_grid3"></div></td></tr></table>
   </odin:tabCont>  
</odin:tab>

<odin:grid property="grid2" applyTo="gridDiv_grid2" title="" width="750" height="200">
<odin:gridDataModel>
  <odin:gridDataCol name="AAB004" />
  <odin:gridDataCol name="YZDATE" />
  <odin:gridDataCol name="HSDATE"/>
  <odin:gridDataCol name="AAE002"/>
  <odin:gridDataCol name="EAE162" type="float"/>
  <odin:gridDataCol name="AAB084" type="float"/>
  <odin:gridDataCol name="EIC048" type="float"/>
  <odin:gridDataCol name="EIC043" type="float"/>
  <odin:gridDataCol name="AAC008"/>
  <odin:gridDataCol name="AAB033"/>
  <odin:gridDataCol name="DZYM" isLast="true"/>
</odin:gridDataModel>
<odin:gridColumnModel>
  <odin:gridColumn id="SALARY" header="单位名称"  dataIndex="AAB004" width="100" />
  <odin:gridColumn  header="应征开始年月" dataIndex="YZDATE"width="100" />  
  <odin:gridColumn  header="核定年月" dataIndex="HSDATE" width="100" />
  <odin:gridColumn  header="结算年月" dataIndex="AAE002" width="100" />
  <odin:gridColumn  header="缴费基数" dataIndex="EAC009" width="100" />
  <odin:gridColumn  header="缴费总数" dataIndex="AAB084" width="100" />
  <odin:gridColumn  header="单位部分" dataIndex="EIC048" width="100" />
  <odin:gridColumn  header="个人部分" dataIndex="EIC043" width="100" />
  <odin:gridColumn  header="人员状态" dataIndex="AAC008" width="100" />
  <odin:gridColumn  header="缴费方式" dataIndex="AAB033" width="100" />
  <odin:gridColumn  header="到账年月" dataIndex="DZYM" width="100" isLast="true"/>
</odin:gridColumnModel>
<odin:griddata>
        ['绍兴轻纺城','200702','200703','200709',1000,5000,3000,2000,'正常','直接','200701'],
        ['中石油','200705','200706','200712',1200,10000,7000,3000,'退休','间接','200703']
</odin:griddata>		
</odin:grid>

<odin:grid property="grid3" applyTo="gridDiv_grid3" title="" width="750" height="200">
<odin:gridDataModel>
  <odin:gridDataCol name="ND" />
  <odin:gridDataCol name="SNLJBJ" type="float"/>
  <odin:gridDataCol name="SNLJLX" type="float"/>
  <odin:gridDataCol name="BNBJ" type="float"/>
  <odin:gridDataCol name="BNLX" type="float"/>
  <odin:gridDataCol name="BNLLBJ" type="float"/>
  <odin:gridDataCol name="BNLJLX" type="float" isLast="true"/>
</odin:gridDataModel>
<odin:gridColumnModel>
  <odin:gridColumn id="ACCOUNT" header="年度"  dataIndex="ND" width="100" />
  <odin:gridColumn  header="上年末累计本金" dataIndex="SNLJBJ"width="100" />  
  <odin:gridColumn  header="上年末累计利息" dataIndex="SNLJLX" width="100" />
  <odin:gridColumn  header="本年本金" dataIndex="BNBJ" width="100" />
  <odin:gridColumn  header="本年利息" dataIndex="BNLX" width="100" />
  <odin:gridColumn  header="本年末累计本金" dataIndex="BNLLBJ" width="100" />
  <odin:gridColumn  header="本年末累计利息" dataIndex="BNLJLX" width="100" isLast="true"/>
</odin:gridColumnModel>
<odin:griddata>
        ['2007','1000','100','500','100','2000','800'],
        ['2006','2000','200','1000','200','4000','1600']
</odin:griddata>		
</odin:grid>

<table border="0" id="myform" align="center" width="750" height="10" cellpadding="0" cellspacing="0">
   <br>
   <tr>
    <td width="430"></td>
    <td></td>
    <td width="70"><odin:button text="&nbsp计    算&nbsp" handler ="doSave" /></td>
    <td width="70"><odin:button text="&nbsp保    存&nbsp" handler ="doSave" /></td>
    <td width="70"><odin:button text="&nbsp关    闭&nbsp" handler ="doSave" /></td>
   </tr>
</table> 
</odin:base>
</body>
</html>

