<%@ page language="java" contentType="text/html; charset=GBK" pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312" />
<title>退职在职人员划账</title>
<odin:head/>
</head>
<body>
<odin:base>
<odin:MDParam></odin:MDParam>

<script type="text/javascript" src="retirement.js"></script>
<script type="text/javascript" src="queryStub.js"></script>

 
 <odin:form action="/com/insigma/siis/local/module/insuredmgmt/retirement/SaveAction.do?method=save" method="post">
 
         
  <odin:toolBar property="myToolBar">
  <odin:separator />
  <odin:fill></odin:fill> 
  	<odin:opLogButtonForToolBar/> 
  <odin:separator />
  <odin:buttonForToolBar text="查询" handler="query1" iconCls="iconToolBarBtnQuery"></odin:buttonForToolBar>
   <odin:separator />
   <odin:buttonForToolBar text="保存" handler="save" iconCls="iconToolBarBtnSave" isLast="true"></odin:buttonForToolBar>   
	</odin:toolBar>
  <odin:gridSelectColJs name="ezd001" codeType="EZD001" ></odin:gridSelectColJs>
  <odin:gridSelectColJs name="aaz289" codeType="AAZ289" ></odin:gridSelectColJs>
  <odin:gridSelectColJs name="aac004" codeType="AAC004" ></odin:gridSelectColJs>

	<odin:editgrid  property="grid" topBarId="myToolBar"  autoFill="false"  width="783" height="436"  >
	<odin:gridJsonDataModel>
	  	<odin:gridDataCol name="check"/>
	   	<odin:gridDataCol name="aac001" />                
	   	<odin:gridDataCol name="eac001" />                
	   	<odin:gridDataCol name="aac003" />                
	   	<odin:gridDataCol name="aac004" />	   	          
	   	<odin:gridDataCol name="aaz289" />	   	          
	   	<odin:gridDataCol name="ezd001" />	   	          
	   	<odin:gridDataCol name="aab001" />                
	   	<odin:gridDataCol name="aae135" />                
	   	<odin:gridDataCol name="aac006" />                
	   	<odin:gridDataCol name="aab004" />                
	   	<odin:gridDataCol name="age" type="int" />	   	
	  	<odin:gridDataCol name="flag" isLast="true"/>   

	</odin:gridJsonDataModel>
	<odin:gridColumnModel>	
    	<odin:gridRowNumColumn />
    	  <odin:gridColumn  header="selectall" gridName="grid"   dataIndex="check"  editor="checkbox" width="30" edited="true"/>
     		<odin:gridColumn header="人员ID"  hidden="true"  edited="true" dataIndex="aac001" />
    		<odin:gridColumn header="社保编码"  width ="80" hidden="true" dataIndex="eac001" />
     		<odin:gridColumn header="姓名"  width="50" dataIndex="aac003" />
     		<odin:gridColumn header="身份证"  width="150" dataIndex="aae135" />
     		<odin:gridColumn header="出生日期"  width="100" dataIndex="aac006" />
     		<odin:gridColumn header="性别"  width="40" dataIndex="aac004" editor="select" codeType="AAC004" edited="false" />
			<odin:gridColumn header="医疗缴费比例"  width ="200" dataIndex="aaz289" editor="select" codeType="AAZ289" edited="false" />
    		<odin:gridColumn header="待遇类型"  width ="80" dataIndex="ezd001" editor="select" codeType="EZD001" edited="false" />
     		<odin:gridColumn header="单位编码"  width="100" dataIndex="aab001" />
     		<odin:gridColumn header="单位名称"  width="200" dataIndex="aab004" />
      		<odin:gridColumn header="年龄"  width="50" dataIndex="age" />
    		<odin:gridColumn  header="标记" dataIndex="flag"   hidden="true" width="100" isLast="true"/>
		</odin:gridColumnModel>
	<odin:gridJsonData>
		{
	 		data:[]	
		}
	</odin:gridJsonData>
</odin:editgrid>
  
</odin:form>
</odin:base>
</body>
</html>
<tags:SysParam/>

