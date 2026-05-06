<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>Insert title here</title>
<%
	response.setHeader("Pragma","No-cache") ;
	response.setHeader("Cache-Control","no-cache");
	response.setDateHeader("Expires", 0);
%>

<odin:head/>
<odin:MDParam></odin:MDParam>
</head>
<body>
<script type="text/javascript" src="MedicalInsureQuery.js"></script>

<odin:base>
<odin:groupBox title="社区在职参保人员查询信息">
	<table border="0"  align="center" width="100%"  cellpadding="0" cellspacing="0">
	   <tr>		       
		 <odin:select property="eab009" label="街道" required="true" codeType="EAB009" onchange="filterEaz076"/>
		 <odin:select property="eaz076" label="社区" codeType="EAZ076"/>
		 <odin:select property="aac031" label="缴费状态" codeType="AAC031" filter="aaa102 <>2"/>
		 <td><odin:button text="查询(alt+Q)"  handler="getMedicalInsure"/></td>    
	   </tr>
	</table>
</odin:groupBox>
<odin:gridSelectColJs name="aae140" codeType="AAE140" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aac008" codeType="AAC008" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aac031" codeType="AAC031" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aaz289" codeType="AAZ289" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aab033" codeType="AAB033" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="eac066" codeType="EAC066" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aac013" codeType="AAC013" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="eac070" codeType="EAC070" ></odin:gridSelectColJs>
<odin:gridWithPagingTool property="queryList" title="社区职工信息(双击某行显示某人的参保险种，单击姓名到人员综合查询，单击单位到单位综合查询)" isFirstLoadData="false"  autoFill="false" forceNoScroll="false" rowDbClick="getPersonInsure"
	width="784" height="268" pageSize="50" url="/com/insigma/siis/local/module/communitymgmt/medicalinsurequery/GetMedicalInsureInCommunityAction.do?method=getMedicalInsureInCommunity">
	   <odin:gridJsonDataModel id="aaz001" root="data" totalProperty="totalCount">
	        <odin:gridDataCol name="aae140" />
			<odin:gridDataCol name="eac001" />
			<odin:gridDataCol name="aac001" />
			<odin:gridDataCol name="aac003" />
			<odin:gridDataCol name="aae135" />
			<odin:gridDataCol name="aac007"/>
			<odin:gridDataCol name="aae041"/>
			<odin:gridDataCol name="eab001"/>
			<odin:gridDataCol name="aae044"/>
			<odin:gridDataCol name="aae180"/>
			<odin:gridDataCol name="aac008"/>
			<odin:gridDataCol name="aac031" isLast="true"/>
			
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
			<odin:gridColumn id="yes" header="社保编号" width="80"
				dataIndex="eac001" edited="false" />
			<odin:gridColumn header="姓名" width="70" dataIndex="aac003"
				edited="false" renderer="changeToUrl"/>
			<odin:gridColumn header="人员ID" width="100" dataIndex="aac001"
				edited="false" hidden="true"/>
			<odin:gridColumn header="身份证号码" width="130" dataIndex="aae135" 
				edited="false"/>
			<odin:gridColumn header="参加工作时间" width="80" dataIndex="aac007"
				edited="false"/>
			<odin:gridColumn header="参保年月" width="70" dataIndex="aae041"
				edited="false"/>
			<odin:gridColumn header="单位编码" width="100" dataIndex="eab001"
				edited="false" hidden="true"/>				
			<odin:gridColumn header="单位名称" width="150" dataIndex="aae044"
				edited="false" renderer="changeToUrl2"/>	
			<odin:gridColumn header="缴费基数" width="80" dataIndex="aae180"
				edited="false" />							
			<odin:gridColumn header="参保状态" width="80" dataIndex="aac008"
				editor="select" codeType="AAC008" edited="false"/>
			<odin:gridColumn header="缴费状态" width="80" dataIndex="aac031"
				editor="select" codeType="AAC031" edited="false" isLast="true"/>				
		</odin:gridColumnModel>
		<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>
</odin:gridWithPagingTool>

<odin:editgrid property="grid1" title="人员参保缴费信息" width="784" height="130" isFirstLoadData="false"  autoFill="false" 
 url="/com/insigma/siis/local/module/communitymgmt/medicalinsurequery/GetPersonnelInsuranceInfoAction.do?method=getPersonnelInsuranceInfo" >
<odin:gridJsonDataModel>
      <odin:gridDataCol name="aaz159"/>
	  <odin:gridDataCol name="aae140"/>
	  <odin:gridDataCol name="eac070"/>
	  <odin:gridDataCol name="aac008"/> 
	  <odin:gridDataCol name="aac031"/>	  
	  <odin:gridDataCol name="aac033" /> 
	  <odin:gridDataCol name="aae030" />  
	  <odin:gridDataCol name="aae041" /> 
	  <odin:gridDataCol name="aae042" />
	  <odin:gridDataCol name="aae031" />  
	  <odin:gridDataCol name="aae036" />
	  <odin:gridDataCol name="aae180"/>
	  <odin:gridDataCol name="aaz289"/> 
	  <odin:gridDataCol name="aae200"/>
	  <odin:gridDataCol name="aae003"/>
	  <odin:gridDataCol name="aac013"/>
	  <odin:gridDataCol name="eac066"/>
	  <odin:gridDataCol name="aae044" isLast="true"/>
</odin:gridJsonDataModel>
<odin:gridColumnModel>
      <odin:gridColumn  header="参保关系ID" width="80" dataIndex="aaz159" edited="false"/>
	  <odin:gridColumn  id="yes" header="险种" width="60" codeType="AAE140" editor="select" edited="false" dataIndex="aae140" />
	  <odin:gridColumn  header="待遇享受状态" width="80" dataIndex="eac070" codeType="EAC070" editor="select" edited="false"/>
	  <odin:gridColumn  header="人员参保状态" width="80" dataIndex="aac008" codeType="AAC008" editor="select" edited="false"/>
	  <odin:gridColumn  header="缴费状态" width="62" dataIndex="aac031" codeType="AAC031" editor="select" edited="false"/>
	  <odin:gridColumn  header="首次参保时间" width="80" dataIndex="aac033"  edited="false"/>
	  <odin:gridColumn  header="本次参保时间"  width="80" dataIndex="aae030"  edited="false"/>
	  <odin:gridColumn  header="参保开始年月"  width="80" dataIndex="aae041" edited="false"/>
	  <odin:gridColumn  header="参保终止年月"  width="80" dataIndex="aae042" edited="false"/>
	  <odin:gridColumn  header="缴费终止日期"  width="80" dataIndex="aae031" edited="false"/>
	  <odin:gridColumn  header="经办日期"  width="120" dataIndex="aae036" edited="false"/>
	  <odin:gridColumn  header="缴费基数" width="60" dataIndex="aae180" edited="false"/>
	  <odin:gridColumn  header="缴费比例" width="150" dataIndex="aaz289" codeType="AAZ289" editor="select" edited="false"/>
	  <odin:gridColumn  header="视同缴费月数" width="80" dataIndex="aae200" />
	  <odin:gridColumn  header="最近缴费年月" width="80" dataIndex="aae003" />
	  <odin:gridColumn  header="用工形式" width="80" dataIndex="aac013" codeType="AAC013" editor="select"/>
	  <odin:gridColumn  header="参保身份" width="80" dataIndex="eac066" codeType="EAC066" editor="select"/>
	  <odin:gridColumn  header="参保单位" width="200" dataIndex="aae044"  isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>		
</odin:editgrid>
</odin:base>
</body>
</html>

