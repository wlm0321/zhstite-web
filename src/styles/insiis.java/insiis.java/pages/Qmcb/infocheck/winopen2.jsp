<%@ page language="java" contentType="text/html; charset=GBK" pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>全民参保信息查询</title>
<odin:head/>
<script type="text/javascript" src="winopen2.js"></script>
<tags:BasicExcelReadAndExp/>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base> 
<tags:SysParam/> 
<odin:tab id="tab" width="100%" height="750" >
   <odin:tabModel>
       <odin:tabItem title="单位基本信息" id="tab1"></odin:tabItem>
       <odin:tabItem title="单位人员参保情况" id="tab2"></odin:tabItem>
       <odin:tabItem title="单位人员待遇享受情况" id="tab3" isLast="true"></odin:tabItem>       
   </odin:tabModel>
    <odin:tabCont itemIndex="tab1" className="tab1">
    <odin:groupBox title="单位信息">
    	<table>
    	<tr>
	    	<odin:select property="xtjd" label="系统节点" readonly="true"></odin:select>
	    	<odin:textEdit property="aab001" label="单位编码" readonly="true"></odin:textEdit>
	    	<odin:textEdit property="aab004" label="单位名称" readonly="true"></odin:textEdit>
	    	<odin:hidden property="aaz001"/>
    	</tr>
    	<tr>
	    	<odin:select property="aab019" label="单位类型" codeType="AAB019" readonly="true"></odin:select>
	    	<odin:textEdit  property="tyxybm" label="统一信用代码" readonly="true"></odin:textEdit>
	    	<odin:select property="aab301" label="所属地" readonly="true"></odin:select>
    	</tr>
    	</table>
    </odin:groupBox>
    <odin:gridSelectColJs name="aae140" codeType="AAE140" ></odin:gridSelectColJs>
	<odin:gridSelectColJs name="aaa027" codeType="AAA027" ></odin:gridSelectColJs>
	<odin:gridSelectColJs name="aab051" codeType="AAB051" ></odin:gridSelectColJs>
	<odin:gridWithPagingTool property="list1" title="查询结果"  isFirstLoadData="false" autoFill="false" forceNoScroll="false" 
			width="900" height="470" pageSize="500" url="/common/pageQueryAction.do?method=query" >
			<odin:gridJsonDataModel root="data" totalProperty="totalCount">
				<odin:gridDataCol name="aae140" />
				<odin:gridDataCol name="aaa027" />
				<odin:gridDataCol name="aae030"/>
				<odin:gridDataCol name="aab051" />
				<odin:gridDataCol name="zcrs"/>
			  	<odin:gridDataCol name="zdrs"/>
			  	<odin:gridDataCol name="dyxsrs" />			  	 
			  	<odin:gridDataCol name="stop1" isLast="true"/>
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>
				<odin:gridColumn  header="险种" dataIndex="aae140" width="80" editor="select" codeType="AAE140" width="100"/>
				<odin:gridColumn  header="参保地" dataIndex="aaa027" width="120"editor="select" codeType="AAA027" width="100"/>
				<odin:gridColumn  header="开始时间"  dataIndex="aae030" width="100"/>
				<odin:gridColumn  header="参保状态" width="100" dataIndex="aab051" editor="select" codeType="AAB051" />				
				<odin:gridColumn  header="正常人数" dataIndex="zcrs" width="80"/>
				<odin:gridColumn  header="中断人数" dataIndex="zdrs" width="80"/>
				<odin:gridColumn  header="享受人数" dataIndex="dyxsrs" width="80"/>
				<odin:gridColumn  header="终止人数" dataIndex="stop1" width="80" isLast="true"/>
			</odin:gridColumnModel>
			<odin:gridJsonData>
				{
					'totalCount':0,
			 		'data':[]	
				}
			</odin:gridJsonData>
		</odin:gridWithPagingTool>		
    </odin:tabCont>
    <odin:tabCont itemIndex="tab2">
    <odin:groupBox title="查询条件">
    <table>
    	<tr>
    		<odin:textEdit property="aae135a" label="身份证" colspan="4"></odin:textEdit>
    		<odin:textEdit property="aac003a" label="姓名" ></odin:textEdit>
    	</tr>
    	<tr>
    	<odin:select property="aae140a" label="险种" codeType="AAE140"colspan="4"></odin:select>
			<td colspan="2" align="center"><odin:button handler="sel2" text="查询"></odin:button></td>
    	</tr>
    </table>    
    </odin:groupBox>
    <odin:gridSelectColJs name="aae140a" codeType="AAE140" ></odin:gridSelectColJs>
    <odin:gridSelectColJs name="aac004a" codeType="AAC004" ></odin:gridSelectColJs>
    <odin:gridSelectColJs name="aac012a" codeType="AAC012" ></odin:gridSelectColJs>
	<odin:gridSelectColJs name="aaa027a" codeType="AAA027" ></odin:gridSelectColJs>
	<odin:gridSelectColJs name="aac031a" codeType="AAC031" ></odin:gridSelectColJs>
	<odin:gridWithPagingTool property="list2" title="查询结果"  isFirstLoadData="false" autoFill="false" forceNoScroll="false" 
			width="900" height="470" pageSize="500" url="/common/pageQueryAction.do?method=query" >
			<odin:gridJsonDataModel root="data" totalProperty="totalCount">
				<odin:gridDataCol name="aae135a" />
				<odin:gridDataCol name="aac003a" />
				<odin:gridDataCol name="aac004a" />
				<odin:gridDataCol name="aac012a" />
				<odin:gridDataCol name="aaa027a" />
				<odin:gridDataCol name="aae140a" />
				<odin:gridDataCol name="aae030a"/>
				<odin:gridDataCol name="aac031a" isLast="true"/>	  	 
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>
				<odin:gridColumn  header="身份证号"  dataIndex="aae135a" width="100"/>
				<odin:gridColumn  header="姓名"  dataIndex="aac003a" width="100"/>
				<odin:gridColumn  header="性别"  dataIndex="aac004a" width="100" editor="select" codeType="AAC004" />
				<odin:gridColumn  header="个人身份"  dataIndex="aac012a" width="100" editor="select" codeType="AAC012"/>
				<odin:gridColumn  header="险种" dataIndex="aae140a" width="80" editor="select" codeType="AAE140" width="100"/>
				<odin:gridColumn  header="参保地" dataIndex="aaa027a" width="120"editor="select" codeType="AAA027" width="100"/>
				<odin:gridColumn  header="参保状态" width="100" dataIndex="aac031a" editor="select" codeType="AAC031"/>				
				<odin:gridColumn  header="开始时间"  dataIndex="aae030a" width="100" isLast="true"/>
			</odin:gridColumnModel>
			<odin:gridJsonData>
				{
					'totalCount':0,
			 		'data':[]	
				}
			</odin:gridJsonData>
		</odin:gridWithPagingTool>		
    </odin:tabCont>
     <odin:tabCont itemIndex="tab3">
    <odin:groupBox title="查询条件">
    <table>
    	<tr>
    		<odin:textEdit property="aae135b" label="身份证"></odin:textEdit>
    		<odin:textEdit property="aac003b" label="姓名"></odin:textEdit>
    		
    	</tr>
    	<tr>
    		<odin:select property="aic161b" label="离休类型" codeType="AIC161"></odin:select>
			<td colspan="2" align="center"><odin:button handler="sel3" text="查询"></odin:button></td>
    	</tr>
    </table>    
    </odin:groupBox>
    <odin:gridSelectColJs name="aae140b" codeType="AAE140" ></odin:gridSelectColJs>
    <odin:gridSelectColJs name="aac004b" codeType="AAC004" ></odin:gridSelectColJs>
	<odin:gridSelectColJs name="aic161b" codeType="AIC161" ></odin:gridSelectColJs>
	<odin:gridSelectColJs name="eae035b" codeType="EAE035" ></odin:gridSelectColJs>
	<odin:gridWithPagingTool property="list3" title="查询结果"  isFirstLoadData="false" autoFill="false" forceNoScroll="false" 
			width="900" height="470" pageSize="500" url="/common/pageQueryAction.do?method=query" >
			<odin:gridJsonDataModel root="data" totalProperty="totalCount">
				<odin:gridDataCol name="aae135b" />
				<odin:gridDataCol name="aac003b" />
				<odin:gridDataCol name="aac004b" />
				<odin:gridDataCol name="aae140b" />
				<odin:gridDataCol name="aic161b" />
				<odin:gridDataCol name="aic162b" />
				<odin:gridDataCol name="eae035b" />
				<odin:gridDataCol name="aae200b" />
				<odin:gridDataCol name="aae201b" />
				<odin:gridDataCol name="aic164b" />
				<odin:gridDataCol name="aae030b" isLast="true"/>	  	 
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>
				<odin:gridColumn  header="身份证号"  dataIndex="aae135b" width="100"/>
				<odin:gridColumn  header="姓名"  dataIndex="aac003b" width="100"/>
				<odin:gridColumn  header="性别"  dataIndex="aac004b" width="100" editor="select" codeType="AAC004" />
				<odin:gridColumn  header="险种" dataIndex="aae140b" width="80" editor="select" codeType="AAE140" width="100"/>
				<odin:gridColumn  header="离休类型" dataIndex="aic161b" width="120" editor="select" codeType="AIC161" width="100"/>
				<odin:gridColumn  header="离休时间" width="100" dataIndex="aic162b" />
				<odin:gridColumn  header="待遇享受状态"  dataIndex="eae035b" width="100" editor="select" codeType="EAE035" width="100"/>
				<odin:gridColumn  header="视同缴费月数"  dataIndex="aae200b" width="100"/>
				<odin:gridColumn  header="实际缴费月数"  dataIndex="aae201b" width="100"/>
				<odin:gridColumn  header="缴费指数"  dataIndex="aic164b" width="100"/>				
				<odin:gridColumn  header="养老水平"  dataIndex="aae030b" width="100" isLast="true"/>
			</odin:gridColumnModel>
			<odin:gridJsonData>
				{
					'totalCount':0,
			 		'data':[]	
				}
			</odin:gridJsonData>
		</odin:gridWithPagingTool>		
    </odin:tabCont>
</odin:tab>
<script>
Ext.onReady(function(){
	var oweData = window.dialogArguments;
	document.all.aab004.value=oweData.get("aab004");
	document.all.aab001.value=oweData.get("aaz001");
	document.all.aaz001.value=oweData.get("aab001");	
	document.all.tyxybm.value=oweData.get("tyxybm");
	odin.setSelectValue("xtjd","嘉兴市本级多险合一系统");
	odin.setSelectValue("aab019",oweData.get("aab019"));
	odin.setSelectValue("aab301","嘉兴市市本级");	
	sel1();
	sel2();
	sel3();
	});
	
</script>
</odin:base>
</body>
</html>

