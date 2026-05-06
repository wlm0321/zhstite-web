<%@ page language="java" contentType="text/html; charset=GBK" pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
 
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>代理人员维护</title>
<odin:head/>

<script type="text/javascript" src="personaltain.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/common/readexcel.js"></script>
<style >
#div1{
	z-index:2;
	left:0px;
 	top:10%;
	position:absolute;
	z-index:1;
}
#div2{
 	position:absolute;
 	left:0px;
	top:10%;
	z-index:1;
}
#div3{
 	position:absolute;
 	left:0px;
 	width:100%;
	top:7%;
	z-index:1;
	 text-align:center;
}
#lab1{
 		 align:center;
 		 color: blue;
}
</style>
<script type="text/javascript">
	onload=function(){
		var date=new Date();
	 	var year=date.getFullYear();
	 	var month=date.getMonth()+1;
	 	var aae041;
	 	if(month<10){
	 		aae041=year+"0"+ month;
	 	}else{
	 		aae041=year+""+ month;
	 	}
	 	document.all.aae041.value=aae041;
	 	document.all.aae042.value=aae041;
	 	document.all.eae007.value=aae041;
	 	document.all.eae008.value=aae041;
	}
</script>
<tags:BasicExcelReadAndExp/>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>

<tags:SysParam/>

<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text=""/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar text="保存" handler="save"/>
	<odin:buttonForToolBar text="项目选择" handler="xmxz"/>
	<odin:buttonForToolBar isLast="true" text="人员选择" handler="ryxz"/>
</odin:toolBar>
<table>
		<tr>
			<td height="26" >&nbsp;</td>
		</tr>
</table>
<div id='div3'>
<label id='lab1'>tip:确定好项目请选择人员</label>
</div>
<div id='div1'>
	   <odin:groupBox title="待遇项目查询"  >
		   	<table width="98%"  cellpadding="0" cellspacing="0" >	
		   	<odin:tabLayOut/>	   	
		   		<tr>					
					<odin:select property="eae002" label="调整政策ID" codeType="EAE022F"></odin:select>
					<odin:textEdit property="aaa036" label="项目代码"></odin:textEdit>
					<odin:textEdit property="aaa037" label="项目名称"></odin:textEdit>
				</tr>
				<tr>					
					<odin:select property="eae029" label="调整方式" codeType="eae029" />
					<odin:textEdit property="eae030" label="调整值" />
				</tr>
				<tr>					
					<odin:dateEdit property="aae041" format="Ym" label="开始年月(6位)" />
					<odin:dateEdit property="aae042" format="Ym" label="终止年月(6位)" />
					<td><odin:button handler="setList2" text="查询项目"/></td>
				</tr>
		   </table>	
		</odin:groupBox>
	
		<odin:gridSelectColJs name="eae022" codeType="EAE022F" ></odin:gridSelectColJs> 
		<odin:gridSelectColJs name="aac004" codeType="aac004" ></odin:gridSelectColJs> 
		<odin:gridSelectColJs name="eae003" codeType="eae003" ></odin:gridSelectColJs> 
		<odin:gridSelectColJs name="eae029" codeType="eae029" ></odin:gridSelectColJs>	
		<odin:gridSelectColJs name="eae060" codeType="eae060" ></odin:gridSelectColJs>	
		<odin:gridWithPagingTool  property="list2" title="调整项目查询结果" isFirstLoadData="false"  autoFill="false" forceNoScroll="false" 
			width="780" height="400" url="/common/pageQueryAction.do?method=query" rowClick="check1">
			<odin:gridJsonDataModel root="data" totalProperty="totalCount">
		   		<odin:gridDataCol name="aae002" />
		   		<odin:gridDataCol name="eae031" />
		   		<odin:gridDataCol name="flag" />
		   		<odin:gridDataCol name="aaa157" />
				<odin:gridDataCol name="aaz308" />
				<odin:gridDataCol name="eae022" />
				<odin:gridDataCol name="eae060" />
				<odin:gridDataCol name="aaa036" />
				<odin:gridDataCol name="aaa037" />
				<odin:gridDataCol name="eae003" />
				<odin:gridDataCol name="eae029" />
				<odin:gridDataCol name="eae030" />
				<odin:gridDataCol name="aae041" />
				<odin:gridDataCol name="aae042" />
				<odin:gridDataCol name="eac163" isLast="true"/>
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>
				<odin:gridRowNumColumn />
				<odin:gridColumn  header="选择" dataIndex="isselect" editor="checkbox" checkBoxClick="check2" edited="true"/>
				<odin:gridColumn  header="事件id" dataIndex="aaz308" hidden="true"/>
				<odin:gridColumn  header="" dataIndex="aaz002" hidden="true"/>
				<odin:gridColumn  header="" dataIndex="aae002" hidden="true"/>
				<odin:gridColumn  header="" dataIndex="eae031" hidden="true"/>
				<odin:gridColumn  header="" dataIndex="flag" hidden="true"/>
				<odin:gridColumn  header="" dataIndex="aaa157" hidden="true"/>
				<odin:gridColumn  header="调整政策ID" dataIndex="eae022" editor="select" width="140"/>
				<odin:gridColumn  header="调整政策ID" dataIndex="eae022old" hidden="true"/>
				<odin:gridColumn  header="调整原因" dataIndex="eae060" width="140" hidden="true"/>
				<odin:gridColumn  header="待遇项目代码" dataIndex="aaa036" width="140"/>
				<odin:gridColumn  header="待遇项目名称" dataIndex="aaa037" width="140"/>
				<odin:gridColumn  header="待遇类别" dataIndex="eae003" width="140"hidden="true"/>
				<odin:gridColumn  header="调整方式" dataIndex="eae029" editor="select" width="140"/>
				<odin:gridColumn  header="调整值" dataIndex="eae030" width="140"/>
				<odin:gridColumn  header="开始年月" dataIndex="aae041" width="140"/>
				<odin:gridColumn  header="终止年月" dataIndex="aae042" width="140"/>
				<odin:gridColumn  header="是否启用低保系数" dataIndex="eac163" width="140" hidden="true" isLast="true" />
			</odin:gridColumnModel>
			<odin:gridJsonData>
				{
					'totalCount':0,
			 		'data':[]	
				}
			</odin:gridJsonData>
		</odin:gridWithPagingTool>
</div>
<div id="div2" style="display:none">
<odin:form action="/com/insigma/siis/local/module/agentgrant/personaltain/SaveAction.do?method=save" method="post">
	<odin:hidden property="saveDate"/>
	<odin:hidden property="rizhi"/>
	<odin:hidden property="aac001"/>
</odin:form>

	   <odin:groupBox title="人员查询条件">
		   	<table width="100%"  cellpadding="0" cellspacing="0" >	
		   	<odin:tabLayOut/>	   	
		   		<tr>					
					<tags:BasicCorpInfoSimple selectSuccess="doChange" />

				</tr>
				<tr>
					<odin:select property="aae116" codeType="aae116" label="待遇发放状态" value="0"/>
					<odin:dateEdit property="eae007" label="待遇开始年月" format="Ym" />
					<odin:dateEdit property="eae008" label="待遇结束年月" format="Ym" />
				</tr>
		   </table>	
		</odin:groupBox>

		<odin:gridSelectColJs name="aac004" codeType="aac004" ></odin:gridSelectColJs>     
		<odin:toolBar property="myToolBar">
 			<odin:fill></odin:fill>
 			<odin:separator />
 			<odin:buttonForToolBar text="全选" handler="seleAll"></odin:buttonForToolBar> 	
 			<odin:separator />
 			<odin:buttonForToolBar text="查询(<U>Q</U>)"  handler="setList1" iconCls="iconToolBarBtnQuery" isLast="true"/>
		</odin:toolBar>
		
		<odin:gridWithPagingTool property="list1" topToolBar="myToolBar" title="查询结果" rowDbClick="doClick" isFirstLoadData="false" autoFill="false" forceNoScroll="false" 
			width="780" height="520" pageSize="2000" url="/common/pageQueryAction.do?method=query">
			<odin:gridJsonDataModel root="data" totalProperty="totalCount">
				<odin:gridDataCol name="aac001" />
				<odin:gridDataCol name="aaz001" />
				<odin:gridDataCol name="aaz159" />
				<odin:gridDataCol name="eae003" />
				<odin:gridDataCol name="eae007" />
				<odin:gridDataCol name="aae145" />
				<odin:gridDataCol name="aae008" />
				<odin:gridDataCol name="aae010" />
				<odin:gridDataCol name="aae116" />
				<odin:gridDataCol name="aab001" />
				<odin:gridDataCol name="aab004" />				
				<odin:gridDataCol name="eac001" />
				<odin:gridDataCol name="aac003" />
				<odin:gridDataCol name="aae135"/>
				<odin:gridDataCol name="aac004"/>
			  	<odin:gridDataCol name="aac006" />
			  	<odin:gridDataCol name="aac007" isLast="true"/>			  
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>
				<odin:gridColumn  header="选择" dataIndex="isselect2" editor="checkbox" edited="true"/>
				<odin:gridColumn  header=""  dataIndex="aac001" width="50" hidden="true"/>
				<odin:gridColumn  header=""  dataIndex="aaz001" width="50" hidden="true"/>
				<odin:gridColumn  header=""  dataIndex="aaz159" width="50" hidden="true"/>
				<odin:gridColumn  header=""  dataIndex="eae003" width="50" hidden="true"/>
				<odin:gridColumn  header=""  dataIndex="eae007" width="50" hidden="true"/>
				<odin:gridColumn  header=""  dataIndex="aae008" width="50" hidden="true"/>
				<odin:gridColumn  header=""  dataIndex="aae010" width="50" hidden="true"/>
				<odin:gridColumn  header=""  dataIndex="aae145" width="50" hidden="true"/>
				<odin:gridColumn  header=""  dataIndex="aae116" width="50" hidden="true"/>
				<odin:gridColumn  header="单位编码" dataIndex="aab001" width="100"/>
				<odin:gridColumn  header="单位名称" dataIndex="aab004" width="200"/>
			    <odin:gridColumn  header="社保编码"  dataIndex="eac001" width="100"/>
			    <odin:gridColumn  header="姓名" dataIndex="aac003" width="50"/>
			    <odin:gridColumn  header="证件号码" dataIndex="aae135" width="140"/>
			    <odin:gridColumn  header="性别" dataIndex="aac004" editor="select" width="35"/>
				<odin:gridColumn  header="出生年月" dataIndex="aac006" width="60" isLast="true"/>				
			</odin:gridColumnModel>
			<odin:gridJsonData>
				{
					'totalCount':0,
			 		'data':[]	
				}
			</odin:gridJsonData>
		</odin:gridWithPagingTool>
</div>

</odin:base>
</body>
</html>

