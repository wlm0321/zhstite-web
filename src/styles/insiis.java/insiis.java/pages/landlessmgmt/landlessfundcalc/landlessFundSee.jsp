<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>被征地单位缴费信息</title>
<odin:head></odin:head>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/medicalmgmt/applyespecially/queryItemStub.js"></script>
<script type="text/javascript" src="landlessFundSee.js"></script>
<script type="text/javascript" src="getlandlessCollectStub.js"></script>
</head>
<body>
<odin:base>
<odin:hidden property="aaz002"/>
<odin:editgrid property="ac43" title="被征地缴费信息" width="770" height="490" grouping="true" groupCol="aae058" counting="true"  autoFill="false" >
<odin:gridJsonDataModel>
  <odin:gridDataCol name="aac003"></odin:gridDataCol>
  <odin:gridDataCol name="aae135" />   
  <odin:gridDataCol name="aae180"/>
  <odin:gridDataCol name="eac003"/>
  <odin:gridDataCol name="aic020"/>
  <odin:gridDataCol name="grje"/>
  <odin:gridDataCol name="bzdje"/>
  <odin:gridDataCol name="aae058" isLast="true"/>
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  <odin:gridRowNumColumn />
  <odin:gridColumn  id="yes" header="姓名"  width="50" dataIndex="aac003"  edited="false"/>
  <odin:gridColumn  header="身份证" width="120" dataIndex="aae135" edited="false"/>
  <odin:gridColumn  header="应缴总金额" dataIndex="aae058" countType="sum" summaryRenderer="odin.defaultSumRender" width="80"/>
  <odin:gridColumn  header="个人账户总金额" dataIndex="grje" countType="sum" summaryRenderer="odin.defaultSumRender" width="80"/>
  <odin:gridColumn  header="被征地专户金额" dataIndex="bzdje" countType="sum" summaryRenderer="odin.defaultSumRender" width="80"/>
  <odin:gridColumn  header="人员缴费基数" width="80"  dataIndex="aae180" edited="false" countType="sum" summaryRenderer="odin.defaultSumRender"/>
  <odin:gridColumn  header="缴费月数" width="80" dataIndex="eac003" edited="false" countType="sum" summaryRenderer="odin.defaultSumRender"/>
  <odin:gridColumn  header="总基数" width="80" dataIndex="aic020" edited="false" countType="sum" summaryRenderer="odin.defaultSumRender" isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>			
</odin:editgrid>

</odin:base>
<script>
Ext.onReady(function(){
	document.all.aaz002.value='<%=request.getParameter("aaz002")%>';
	var aaa=document.all.aaz002.value;
	if(aaa!=null&&aaa!="null"){
		getlandlessFundSee();
	}
});
</script>
</body>
</html>
<tags:SysParam/>
<tags:SysCalControl/>

