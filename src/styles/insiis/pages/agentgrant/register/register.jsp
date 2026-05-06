<%@ page language="java" contentType="text/html; charset=GBK" pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>代发人员登记</title>
<odin:head/>

<script type="text/javascript" src="register.js"></script>
<script type="text/javascript" src="checkshujuStub.js"></script>

<tags:BasicExcelReadAndExp/>
<odin:MDParam></odin:MDParam>
<style >
#div1{
	width: 100%;
	height:100%;
	background:blue;  
	filter:alpha(opacity=30);  
	-moz-opacity:0.3; 
	opacity:0.3;  
	z-index:2;
	left:0px;
 	top:0px;
	position:absolute;
}
#div2{
 	position:absolute;
 	left:0px;
 	top:0px;
	z-index:1;
}
#div3{
	
	border-color: blue;
	border-style: solid;
	border-width: 1px;
	background:white;  
	filter:alpha(opacity=100);  
	-moz-opacity:1; 
	opacity:1;  
	z-index:2;
	left:27%;
	top:20%;
	width: 50%;
	height:40%;
 	position:relative;
	z-index:3;
	text-align: center;
}
.aa{
	filter:alpha(opacity=100);  
	-moz-opacity:1; 
	opacity:1;  
	z-index:0;
 	position:relative;
	z-index:4;
}
</style>
</head>
<body>
<odin:base>
<div id="div1" style="display:none" >
	
</div>
<div id="div3" style="display:none">
			<br/>
		    <label><font color="red">*序号,*身份证,*姓名</font><br/><font color="#FF8000">-单位编号,-开户银行名称,-银行帐号,
		    -银行账户名称,-收款人姓名</font><br/><font color="#9AFF02">+收款人邮政编码,+联系电话,+待遇享受开始年月,+待遇享受终止年月,+收款人地址</font></label>
		    <br/>
		    <label> <font size="2"> tip:* 为必填，- 若为空默认取养老待遇（若无养老待遇则请填写），+ 若无取默认 </font></label><br/>
			<input type="file" id="upfile" name="upfile" /><br/>
		<input type="button" value="确定" onclick="queding()" class="aa"/>
		<input type="button" value="取消" onclick="quxiao()" class="aa"/>
</div>
<div id="div2">
<odin:window src="/sys/excel/simpleExpExcelWindow.jsp" title="导出数据" id="simpleExpWin" height="160"></odin:window>

<odin:keyMap property="testAddKey">
    <odin:keyMapItem key="Q" alt="true" fn="doQuery" isLast="true"></odin:keyMapItem>
</odin:keyMap>

<tags:SysParam/>
<table>
	<tr>
		<td height="26" >&nbsp;</td>
	</tr>
</table>
<tags:BasicEmpInfo  onPersonSelected="canBenefitPause"/>

<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text=""/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar isLast="save" text="保存" handler="download"/>
	<odin:buttonForToolBar isLast="true" text="查询" handler="doQuery1"/>
</odin:toolBar>
<odin:form action="/com/insigma/siis/local/module/agentgrant/register/SaveAction.do?method=save" method="post">
	<odin:hidden property="saveDate"/>
	<odin:hidden property="rizhi"/>
</odin:form>
<table width="100%" align="center" >
<tr>
	<td>
	   <odin:groupBox title="查询条件">
		   	<table width="98%"  cellpadding="0" cellspacing="0" >	
		   	<odin:tabLayOut/>	   	
		   		<tr>					
					<tags:BasicCorpInfoSimple selectSuccess="doChange"/>
					<odin:select property="aae116" codeType="aae116" label="待遇发放状态" value="0"/>
				</tr>
		   </table>	
		</odin:groupBox>
	</td>	   
</tr>
<odin:hidden property="aac001"/>
<tr>
	<td>
	
		<odin:gridSelectColJs name="aac004" codeType="aac004" ></odin:gridSelectColJs>     
		<odin:toolBar property="myToolBar">
 			<odin:fill></odin:fill>
 			<odin:separator />
 			<odin:buttonForToolBar text="已选数据导出" handler="exceldaochu2"></odin:buttonForToolBar>
 			<odin:separator />
 			<odin:buttonForToolBar text="未选数据导出" handler="exceldaochu"></odin:buttonForToolBar>
 			<odin:separator />
 			<odin:buttonForToolBar text="导入" handler="daoru"></odin:buttonForToolBar>
 			<odin:separator />
 			<odin:buttonForToolBar text="全选" handler="seleAll"></odin:buttonForToolBar> 	 	
 			<odin:separator />
 			<odin:buttonForToolBar text="查询(<U>Q</U>)"  handler="doQuery" iconCls="iconToolBarBtnQuery" isLast="true"/>
		</odin:toolBar>
		
		<odin:gridWithPagingTool property="list" topToolBar="myToolBar" title="查询结果" rowDbClick="doClick" isFirstLoadData="false" autoFill="false" forceNoScroll="false" 
			width="780" height="520" pageSize="2000" url="/common/pageQueryAction.do?method=query">
			<odin:gridJsonDataModel root="data" totalProperty="totalCount">
				<odin:gridDataCol name="isselect" type="boolean"/>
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
			  	<odin:gridDataCol name="aac007" />
			  	<odin:gridDataCol name="eaz049" />
			  	<odin:gridDataCol name="aae009" />
			  	<odin:gridDataCol name="eac014" />
			  	<odin:gridDataCol name="eac015" />
			  	<odin:gridDataCol name="eac016" />
			  	<odin:gridDataCol name="eab009" />
			  	<odin:gridDataCol name="eab030" />
			  	<odin:gridDataCol name="aae005" />
			  	<odin:gridDataCol name="aae006" />
			  	<odin:gridDataCol name="aae007" />
			  	<odin:gridDataCol name="err" />			  
				<odin:gridDataCol name="aae013" isLast="true"/>
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>
				<odin:gridColumn  header="选择"  dataIndex="isselect" editor="checkbox" edited="true" />
				
				<odin:gridColumn  header=""  dataIndex="eac015" width="50" hidden="true"/>
				<odin:gridColumn  header=""  dataIndex="eac016" width="50" hidden="true"/>
				<odin:gridColumn  header=""  dataIndex="eab009" width="50" hidden="true"/>
				<odin:gridColumn  header=""  dataIndex="eab030" width="50" hidden="true"/>
				<odin:gridColumn  header=""  dataIndex="aae005" width="50" hidden="true"/>
				<odin:gridColumn  header=""  dataIndex="aae006" width="50" hidden="true"/>
				<odin:gridColumn  header=""  dataIndex="aae007" width="50" hidden="true"/>
				<odin:gridColumn  header=""  dataIndex="aac001" width="50" hidden="true"/>
				<odin:gridColumn  header=""  dataIndex="aaz001" width="50" hidden="true"/>
				<odin:gridColumn  header=""  dataIndex="aaz159" width="50" hidden="true"/>
				<odin:gridColumn  header=""  dataIndex="eae003" width="50" hidden="true"/>
				<odin:gridColumn  header=""  dataIndex="eae007" width="50" hidden="true"/>
				<odin:gridColumn  header=""  dataIndex="aae008" width="50" hidden="true"/>				
				<odin:gridColumn  header=""  dataIndex="aae145" width="50" hidden="true"/>
				<odin:gridColumn  header=""  dataIndex="aae116" width="50" hidden="true"/>
				<odin:gridColumn  header="单位编码" dataIndex="aab001" width="100"/>
				<odin:gridColumn  header="单位名称" dataIndex="aab004" width="200"/>
			    <odin:gridColumn  header="社保编码"  dataIndex="eac001" width="100"/>
			    <odin:gridColumn  header="姓名" dataIndex="aac003" width="50"/>
			    <odin:gridColumn  header="证件号码" dataIndex="aae135" width="140"/>
			    <odin:gridColumn  header="性别" dataIndex="aac004" editor="select" width="35"/>
				<odin:gridColumn  header="出生年月" dataIndex="aac006" width="60"/>
				<odin:gridColumn  header="开户银行名称"  dataIndex="eaz049" width="50"/>
				<odin:gridColumn  header="银行帐号"  dataIndex="aae009" width="50" />
				<odin:gridColumn  header="银行账户名称"  dataIndex="aae010" width="50" />
				<odin:gridColumn  header="收款人姓名"  dataIndex="eac014" width="50" />
				<odin:gridColumn  header="错误信息" dataIndex="err" width="60"/>
				<odin:gridColumn  header="备注" dataIndex="aae013" width="200" isLast="true"/>				
			</odin:gridColumnModel>
			<odin:gridJsonData>
				{
					'totalCount':0,
			 		'data':[]	
				}
			</odin:gridJsonData>
		</odin:gridWithPagingTool>
	</td>
</tr>
	
</table>

</div>
</odin:base>
</body>
</html>

