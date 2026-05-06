<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
 
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>居保新参保</title>
<odin:head/>
<tags:BasicExcelReadAndExp/>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="peopleInfo.js"></script>
</head>
<body>
<odin:base>
<tags:BasicEmpInfo onPersonSelected="checkPersonInfo"  />
<odin:hidden property="aac001"/>


	<odin:gridSelectColJs name="aac008" codeType="AAC008" ></odin:gridSelectColJs>
	<odin:gridSelectColJs name="aac031" codeType="AAC031" ></odin:gridSelectColJs>
	<odin:gridSelectColJs name="aaz289" codeType="AAZ289" ></odin:gridSelectColJs>
	<odin:gridSelectColJs name="aae140" codeType="AAE140" ></odin:gridSelectColJs>
		<odin:gridWithPagingTool property="list1" title="参保情况"  isFirstLoadData="false" autoFill="false" forceNoScroll="false" 
			width="750" height="200" pageSize="500" url="/common/pageQueryAction.do?method=query" >
			<odin:gridJsonDataModel root="data" totalProperty="totalCount">
				<odin:gridDataCol name="aac001"/> 
	  			<odin:gridDataCol name="aab001"/> 
	  			<odin:gridDataCol name="aaz001"/>  
				<odin:gridDataCol name="aab004"/> 
	  			<odin:gridDataCol name="aaz289"/>
	  			<odin:gridDataCol name="aae140"/>
				<odin:gridDataCol name="aic020"/>
	  			<odin:gridDataCol name="aac031"/>
	  			<odin:gridDataCol name="aac033"/> 
	  			<odin:gridDataCol name="aac008"/>
	  			<odin:gridDataCol name="aae036" isLast="true"/> 
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>
				<odin:gridColumn  header="人员编号" hidden="true" edited="false" dataIndex="aac001" />
	  			<odin:gridColumn  header="单位内码" hidden="true"  dataIndex="aaz001" />
	  			<odin:gridColumn  header="单位编码" width="80" dataIndex="aab001" />
	  			<odin:gridColumn  header="单位名称" width="120" dataIndex="aab004"  edited="false"/>
	  			<odin:gridColumn  header="险种" width="80" dataIndex="aae140" editor="select" codeType="AAE140" edited="false"/>
				<odin:gridColumn  header="征缴规则" width="100" dataIndex="aaz289" editor="select" codeType="AAZ289" edited="false"/>
	  			<odin:gridColumn  header="缴费基数" width="80" dataIndex="aic020" hidden="true" />
				<odin:gridColumn  header="首次参保时间" width="100" dataIndex="aac033" />
	 			<odin:gridColumn  header="缴费状态" width="100" dataIndex="aac031" editor="select" codeType="AAC031" edited="false"/>
	  			<odin:gridColumn  header="参保状态"  width="100" dataIndex="aac008" editor="select" codeType="AAC008" edited="false"/>
				<odin:gridColumn  header="经办时间" width="100"  dataIndex="aae036"  edited="false" isLast="true"/>
			</odin:gridColumnModel>
			<odin:gridJsonData>
				{
					'totalCount':0,
			 		'data':[]	
				}
			</odin:gridJsonData>
			</odin:gridWithPagingTool>

	<odin:gridSelectColJs name="aae078" codeType="AAE078" ></odin:gridSelectColJs>
	<odin:gridSelectColJs name="aae079" codeType="AAE079" ></odin:gridSelectColJs>
	<odin:gridSelectColJs name="aaz289" codeType="AAZ289" ></odin:gridSelectColJs>
	<odin:gridSelectColJs name="eac002" codeType="EAC002" ></odin:gridSelectColJs>
	<odin:gridSelectColJs name="aae140" codeType="AAE140" ></odin:gridSelectColJs>
	<odin:gridSelectColJs name="aae017" codeType="AAE017" ></odin:gridSelectColJs>
		<odin:gridWithPagingTool property="list2" title="缴费情况"  isFirstLoadData="false" autoFill="false" forceNoScroll="false" 
			width="750" height="250" pageSize="500" url="/common/pageQueryAction.do?method=query" >
			<odin:gridJsonDataModel root="data" >
				<odin:gridDataCol name="aac001"/> 
	  			<odin:gridDataCol name="aab001"/> 
	  			<odin:gridDataCol name="aaz001"/>  
				<odin:gridDataCol name="aab004"/> 
	  			<odin:gridDataCol name="aaz289"/>
				<odin:gridDataCol name="aae001"/>
	  			<odin:gridDataCol name="aae002"/>
	  			<odin:gridDataCol name="eac002"/> 
	  			<odin:gridDataCol name="aic020"/>
	  			<odin:gridDataCol name="aae020"/> 
	  			<odin:gridDataCol name="aae021"/>
				<odin:gridDataCol name="aae022"/>
	  			<odin:gridDataCol name="aae023"/>
	  			<odin:gridDataCol name="aae024"/> 
	  			<odin:gridDataCol name="aae025"/>
	  			<odin:gridDataCol name="aae017"/>
	  			<odin:gridDataCol name="aae078"/> 
	  			<odin:gridDataCol name="aae140"/>
	  			<odin:gridDataCol name="aae079" isLast="true"/> 
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>
				<odin:gridColumn  header="人员编号" edited="false" hidden="true" dataIndex="aac001" />
	  			<odin:gridColumn  header="单位内码" dataIndex="aaz001" hidden="true" />
	  			<odin:gridColumn  header="单位编码" width="80" dataIndex="aab001" />
	  			<odin:gridColumn  header="单位名称" width="120" dataIndex="aab004"  edited="false"/>
	  			<odin:gridColumn  header="年份" width="80" dataIndex="aae001"  edited="false"/>
	  			<odin:gridColumn  header="险种" width="80" dataIndex="aae140" editor="select" codeType="AAE140" edited="false"/>
				<odin:gridColumn  header="征缴规则" width="120" dataIndex="aaz289" editor="select" codeType="AAZ289" edited="false"/>
				<odin:gridColumn  header="人员应征" width="80" dataIndex="eac002" editor="select" codeType="EAC002" edited="false"/>
	  			<odin:gridColumn  header="缴费基数" width="80" dataIndex="aic020" hidden="true" />
	  			<odin:gridColumn  header="单位应缴" width="80" dataIndex="aae020" hidden="true" />
	  			<odin:gridColumn  header="单位划账" width="80" dataIndex="aae021" hidden="true" />
	  			<odin:gridColumn  header="个人应缴" width="80" dataIndex="aae022"  />
	  			<odin:gridColumn  header="个人划账" width="80" dataIndex="aae023" hidden="true" />
	  			<odin:gridColumn  header="财政应缴" width="80" dataIndex="aae024"  />
				<odin:gridColumn  header="财政划账" width="80" dataIndex="aae025" hidden="true" />
	 			<odin:gridColumn  header="核销状态" width="80" dataIndex="aae017" editor="select" codeType="AAE017" edited="false"/>
	  			<odin:gridColumn  header="到账状态"  width="80" dataIndex="aae078" editor="select" codeType="AAE078" edited="false"/>
				<odin:gridColumn  header="到账时间" width="100"  dataIndex="aae079"  edited="false" isLast="true"/>
			</odin:gridColumnModel>
			<odin:gridJsonData>
				{
					'totalCount':0,
			 		'data':[]	
				}
			</odin:gridJsonData>
			</odin:gridWithPagingTool>
		 
</odin:base>
</body>
</html>

