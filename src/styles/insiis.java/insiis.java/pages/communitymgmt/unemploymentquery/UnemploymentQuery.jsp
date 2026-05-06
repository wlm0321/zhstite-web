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
<script type="text/javascript" src="UnemploymentQuery.js"></script>
<odin:base>
<odin:groupBox title="社区在职参保人员查询信息">
	<table border="0"  align="center" width="100%"  cellpadding="0" cellspacing="0">
	   <tr>		       
		 <odin:select property="eab009" label="街道" required="true" codeType="EAB009" onchange="filterEaz076"/>
		 <odin:select property="eaz076" label="社区" codeType="EAZ076"/>
		 <td><odin:button text="查询(alt+Q)"  handler="getUnemployInfo"/></td>    
	   </tr>
	</table>
</odin:groupBox>
<odin:gridSelectColJs name="aae140" codeType="AAE140" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="eae003" codeType="EAE003" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aae008" codeType="AAE008" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aae116" codeType="AAE116" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aae145" codeType="AAE145" ></odin:gridSelectColJs>

<odin:gridWithPagingTool property="queryList" title="社区职工信息(双击某行显示某人的定期待遇发放档案，单击姓名到人员综合查询，单击单位到单位综合查询)" isFirstLoadData="false"  autoFill="false" forceNoScroll="false" rowDbClick="getPersonTreatment"
	width="784" height="268" pageSize="50" url="/com/insigma/siis/local/module/communitymgmt/unemploymentquery/GetUnemploymentInfoInCommunityAction.do?method=getUnemploymentInfoInCommunity">
	        <odin:gridJsonDataModel id="aac001" root="data" totalProperty="totalCount">
	        <odin:gridDataCol name="aac001" />
	        <odin:gridDataCol name="eac001" />
			<odin:gridDataCol name="aac003" />
			<odin:gridDataCol name="ejc001" />
			<odin:gridDataCol name="ejc006" />
			<odin:gridDataCol name="ajc092" />
			<odin:gridDataCol name="ajc059"/>
			<odin:gridDataCol name="aae044"/>
			<odin:gridDataCol name="ajc151"/>
			<odin:gridDataCol name="ajc076"/>
			<odin:gridDataCol name="ajc097"/>
			<odin:gridDataCol name="aae005"/>
			<odin:gridDataCol name="eac101"/>
			<odin:gridDataCol name="aae006"/>
			<odin:gridDataCol name="eab001" isLast="true"/>
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
			<odin:gridColumn id="yes" header="人员ID" width="80"
				dataIndex="aac001" edited="false" hidden="true"/>
			<odin:gridColumn header="社保编码" width="100" dataIndex="eac001"
				edited="false"/>				
			<odin:gridColumn header="姓名" width="70" dataIndex="aac003"
				edited="false" renderer="changeToUrl"/>
			<odin:gridColumn header="失业证号" width="80" dataIndex="ejc001" 
				edited="false"/>
			<odin:gridColumn header="低标准累计缴费月数" width="80" dataIndex="ejc006"
				edited="false"/>
			<odin:gridColumn header="正常累计缴费月数" width="80" dataIndex="ajc092"
				edited="false"/>
			<odin:gridColumn header="上次剩余享受月数" width="80" dataIndex="ajc059"
				edited="false" />	
			<odin:gridColumn header="失业前单位" width="120" dataIndex="aae044" renderer="changeToUrl2" edited="false" />								
			<odin:gridColumn header="本次核定失业金" width="80" dataIndex="ajc151"
				edited="false" />	
			<odin:gridColumn header="本次核定医疗补助金" width="80" dataIndex="ajc076"
				edited="false" />							
			<odin:gridColumn header="本次核定享受月数" width="80" dataIndex="ajc097"
				 edited="false"/>
			<odin:gridColumn header="联系电话" width="80" dataIndex="aae005"
				 edited="false" />		
			<odin:gridColumn header="手机" width="80" dataIndex="eac101"
				 edited="false" />	
			<odin:gridColumn header="联系地址" width="80" dataIndex="aae006"
				 edited="false" />	
			<odin:gridColumn header="单位编码" width="80" dataIndex="eab001"
				 edited="false" hidden="true" isLast="true"/>																			
		</odin:gridColumnModel>
		<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>
</odin:gridWithPagingTool>

<odin:editgrid property="grid1" title="定期待遇发放档案" width="784" height="130" isFirstLoadData="false"  autoFill="false" 
   url="/com/insigma/siis/local/module/communitymgmt/unemploymentquery/GetUnemploymentTreatmentInfoAction.do?method=getUnemploymentTreatmentInfo">
<odin:gridJsonDataModel>
      <odin:gridDataCol name="aaz159"/>
	  <odin:gridDataCol name="aae140"/>
	  <odin:gridDataCol name="eae003"/>
	  <odin:gridDataCol name="eae007"/> 
	  <odin:gridDataCol name="eae008"/>	  
	  <odin:gridDataCol name="aae116" /> 
	  <odin:gridDataCol name="aae145" />  
	  <odin:gridDataCol name="aae009" /> 
	  <odin:gridDataCol name="aae008" />
	  <odin:gridDataCol name="aae010" isLast="true"/>
</odin:gridJsonDataModel>
<odin:gridColumnModel>
      <odin:gridColumn  header="参保关系ID" width="80" dataIndex="aaz159" edited="false"/>
	  <odin:gridColumn  id="yes" header="险种" width="60" codeType="AAE140" editor="select" edited="false" dataIndex="aae140" />
	  <odin:gridColumn  header="待遇类别" width="80" dataIndex="eae003" codeType="EAE003" editor="select" edited="false"/>
	  <odin:gridColumn  header="待遇开始年月" width="90" dataIndex="eae007"  edited="false"/>
	  <odin:gridColumn  header="待遇终止年月" width="90" dataIndex="eae008"  edited="false"/>
	  <odin:gridColumn  header="待遇发放状态" width="90" dataIndex="aae116" codeType="AAE116" editor="select" edited="false"/>
	  <odin:gridColumn  header="支付方式"  width="80" dataIndex="aae145" codeType="AAE145" editor="select" edited="false"/>
	  <odin:gridColumn  header="银行账户名称"  width="80" dataIndex="aae009" edited="false"/>
	  <odin:gridColumn  header="银行行号"  width="80" dataIndex="aae008" codeType="AAE008" editor="select"  edited="false"/>
	  <odin:gridColumn  header="银行帐号"  width="130" dataIndex="aae010" edited="false" isLast="true"/>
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

