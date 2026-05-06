<%@ page language="java" contentType="text/html; charset=GBK" pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
 
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>代发项目维护</title>
<odin:head/>

<script type="text/javascript" src="maintain.js"></script>

<script type="text/javascript" src="<%=request.getContextPath()%>/pages/common/readexcel.js"></script>

<tags:BasicExcelReadAndExp/>
<odin:MDParam></odin:MDParam>
<style >
#div1{
	z-index:2;
	left:0px;
 	top:10%;
	position:absolute;
	z-index:3;
}
#div2{
 	position:absolute;
 	left:0px;
	top:8%;
	z-index:1;
}
#div3{
 	position:absolute;
 	left:0px;
	top:8%;
	z-index:2;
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
	 	document.all.aae041_1.value=aae041;
	 	document.all.aae041_2.value=aae041;
	 }
</script>
</head>
<body>
<odin:base>


<odin:keyMap property="testAddKey">
    <odin:keyMapItem key="W" alt="true"  fn="odin.openOpLogList"></odin:keyMapItem>
	<odin:keyMapItem key="S" alt="true"  fn="save" isLast="true"></odin:keyMapItem>
</odin:keyMap>


<table>
	<tr>
		<td height="26" >&nbsp;</td>
	</tr>
</table>
<tags:SysParam/>
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text=""/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar text="增加"  handler="add" />
	<odin:buttonForToolBar text="删除"  handler="dele"  />
	<odin:buttonForToolBar text="修改"  handler="modify" isLast="true"/>
</odin:toolBar>
<odin:form action="/com/insigma/siis/local/module/agentgrant/maintain/SaveAction.do?method=save" method="post">
<odin:hidden property="saveDate"/>
<odin:hidden property="flag"/> 
<odin:hidden property="rizhi"/> 

	<div id="div1">
	 <odin:groupBox title="待遇调整政策" >
		   	<table width="100%"  cellpadding="0" cellspacing="0" >
		   	<odin:tabLayOut/>
				<tr> 
					<odin:select property="eae022" label="调整政策ID" codeType="EAE022F" value='121' onchange="eae022Change()"/>
					<odin:textEdit property="aae041" label="开始年月(6位)" />
		   			<odin:textEdit property="aae042" label="终止年月(6位)" />		   			
				</tr>
				<tr>	
		   			<odin:select property="eae029" label="调整方式" codeType="eae029" value="0" />	
		   			<odin:textEdit property="aaa036" label="待遇项目代码" value='119067' />
		   			<odin:textEdit property="aaa037" label="待遇项目名称"/>
		   		</tr>
		   		<tr>
		   			<odin:textEdit property="eae030" label="调整值" />
		   			<td><input type="button" value="保存" onclick="save1()"/></td>
		   		</tr>
		   		</table>
		</odin:groupBox>
	</div>
</odin:form>
	<div id="div2" style="display:none">

			<odin:groupBox title="查询条件">
				<table width="100%"  cellpadding="0" cellspacing="0" >
				<odin:tabLayOut/>
					<tr>
						<odin:select property="eae022_1" label="调整政策ID" required="true" codeType="EAE022F"/>
						<odin:dateEdit property="aae041_1" label="开始年月" format="Ym" />
						<odin:textEdit property="aaa037_1" label="待遇项目名称" />
					</tr>
				</table>
			</odin:groupBox>

		<odin:gridSelectColJs name="eae022" codeType="EAE022F" ></odin:gridSelectColJs> 
		<odin:gridSelectColJs name="aac004" codeType="aac004" ></odin:gridSelectColJs> 
		<odin:gridSelectColJs name="eae003" codeType="eae003" ></odin:gridSelectColJs> 
		<odin:gridSelectColJs name="eae029" codeType="eae029" ></odin:gridSelectColJs>	
		<odin:gridSelectColJs name="eae060" codeType="eae060" ></odin:gridSelectColJs>	
		<odin:toolBar property="myToolBar">
 			<odin:fill></odin:fill>
 			<odin:separator />
 			<odin:buttonForToolBar text="查询数据" handler="getInfo"  ></odin:buttonForToolBar>
 			<odin:buttonForToolBar text="确认修改" handler="save2"  isLast="true"></odin:buttonForToolBar>	
		</odin:toolBar>
		<odin:editgrid  topBarId="myToolBar"  property="list" title="调整人员查询结果" isFirstLoadData="false"  autoFill="false" forceNoScroll="false" 
			width="780" height="490" url="/common/pageQueryAction.do?method=query" >
			<odin:gridJsonDataModel root="data" totalProperty="totalCount">
		   		<odin:gridDataCol name="aaz002" />
		   		<odin:gridDataCol name="aae002" />
		   		<odin:gridDataCol name="eae031" />
		   		<odin:gridDataCol name="prseno" />
		   		<odin:gridDataCol name="cccccc" />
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
				<odin:gridDataCol name="nfbs" />
				<odin:gridDataCol name="eac163" isLast="true"/>
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>
				<odin:gridRowNumColumn />
				<odin:gridColumn  header="选择" dataIndex="isselect" editor="checkbox" edited="true"/>
				<odin:gridColumn  header="事件id" dataIndex="aaz308" hidden="true"/>
				<odin:gridColumn  header="" dataIndex="bbbbb" hidden="true"/>
				<odin:gridColumn  header="能否被删" dataIndex="nfbs" hidden="true"/>
				<odin:gridColumn  header="" dataIndex="aaz002" hidden="true"/>
				<odin:gridColumn  header="" dataIndex="aae002" hidden="true"/>
				<odin:gridColumn  header="" dataIndex="eae031" hidden="true"/>
				<odin:gridColumn  header="" dataIndex="prseno" hidden="true"/>
				<odin:gridColumn  header="" dataIndex="cccccc" hidden="true"/>
				<odin:gridColumn  header="" dataIndex="flag" hidden="true"/>
				<odin:gridColumn  header="" dataIndex="aaa157" hidden="true"/>
				<odin:gridColumn  header="调整政策ID" dataIndex="eae022" editor="select" width="140" edited="true" codeType="EAE022F"/>
				<odin:gridColumn  header="调整政策ID" dataIndex="eae022old" hidden="true"/>
				<odin:gridColumn  header="调整原因" dataIndex="eae060" width="140" hidden="true"/>
				<odin:gridColumn  header="待遇项目代码" dataIndex="aaa036" width="140" edited="true"  editor="text"/>
				<odin:gridColumn  header="待遇项目名称" dataIndex="aaa037" width="140" edited="true"  editor="text"/>
				<odin:gridColumn  header="待遇类别" dataIndex="eae003" width="140"hidden="true"/>
				<odin:gridColumn  header="调整方式" dataIndex="eae029" editor="select" width="140" edited="true"  codeType="EAE029"/>
				<odin:gridColumn  header="调整值" dataIndex="eae030" width="140" edited="true"  editor="text"/>
				<odin:gridColumn  header="开始年月" dataIndex="aae041" width="140" edited="true"  editor="text"/>
				<odin:gridColumn  header="终止年月" dataIndex="aae042" width="140" edited="true"  editor="text"/>
				<odin:gridColumn  header="是否启用低保系数" dataIndex="eac163" width="140" hidden="true" isLast="true" />
			</odin:gridColumnModel>
			<odin:gridJsonData>
				{
					'totalCount':0,
			 		'data':[]	
				}
			</odin:gridJsonData>
		</odin:editgrid>
	</div>
	<div id="div3" style="display:none">

			<odin:groupBox title="查询条件">
				<table width="100%"  cellpadding="0" cellspacing="0" >
				<odin:tabLayOut/>
					<tr>
						<odin:select property="eae022_2" label="调整政策ID" required="true" codeType="EAE022F"/>
						<odin:dateEdit property="aae041_2" label="开始年月" format="Ym" />
						<odin:textEdit property="aaa037_2" label="待遇项目名称" />
					</tr>
				</table>
			</odin:groupBox>

		<odin:gridSelectColJs name="eae022" codeType="EAE022F" ></odin:gridSelectColJs> 
		<odin:gridSelectColJs name="aac004" codeType="aac004" ></odin:gridSelectColJs> 
		<odin:gridSelectColJs name="eae003" codeType="eae003" ></odin:gridSelectColJs> 
		<odin:gridSelectColJs name="eae029" codeType="eae029" ></odin:gridSelectColJs>	
		<odin:gridSelectColJs name="eae060" codeType="eae060" ></odin:gridSelectColJs>	
		<odin:toolBar property="myToolBar2">
 			<odin:fill></odin:fill>
 			<odin:separator />
 			<odin:buttonForToolBar text="查询数据" handler="getInfo2"  ></odin:buttonForToolBar>
 			<odin:buttonForToolBar text="确认删除" handler="save3"   isLast="true"></odin:buttonForToolBar>	
		</odin:toolBar>
		<odin:gridWithPagingTool  topToolBar="myToolBar2"  property="list2" title="调整人员查询结果" isFirstLoadData="false"  autoFill="false" forceNoScroll="false" 
			width="780" height="490" url="/common/pageQueryAction.do?method=query" >
			<odin:gridJsonDataModel root="data" totalProperty="totalCount">
		   		<odin:gridDataCol name="aaz002" />
		   		<odin:gridDataCol name="aae002" />
		   		<odin:gridDataCol name="eae031" />
		   		<odin:gridDataCol name="prseno" />
		   		<odin:gridDataCol name="cccccc" />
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
				<odin:gridDataCol name="nfbs" />
				<odin:gridDataCol name="eac163" isLast="true"/>
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>
				<odin:gridRowNumColumn />
				<odin:gridColumn  header="选择" dataIndex="isselect" editor="checkbox" edited="true"/>
				<odin:gridColumn  header="事件id" dataIndex="aaz308" hidden="true"/>
				<odin:gridColumn  header="" dataIndex="bbbbb" hidden="true"/>
				<odin:gridColumn  header="能否被删" dataIndex="nfbs" hidden="true"/>
				<odin:gridColumn  header="" dataIndex="aaz002" hidden="true"/>
				<odin:gridColumn  header="" dataIndex="aae002" hidden="true"/>
				<odin:gridColumn  header="" dataIndex="eae031" hidden="true"/>
				<odin:gridColumn  header="" dataIndex="prseno" hidden="true"/>
				<odin:gridColumn  header="" dataIndex="cccccc" hidden="true"/>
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
	
<odin:hidden property="eae031"/><!-- SQL条件 -->	
<odin:hidden property="eac163"/>





<tags:SysParam/>
</odin:base>
</body>
</html>

