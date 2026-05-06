<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>农保缴费</title>
<odin:head/>
 
<script type="text/javascript" src="insurereg.js"></script>
<script type="text/javascript" src="Ac02InfoStub.js"></script>
<script type="text/javascript" src="Ac20InfoStub.js"></script>
<script type="text/javascript" src="getErz001Stub.js"></script>
<script type="text/javascript" src="searchpersonStub.js"></script>
<script type="text/javascript" src="sycheckaaz001Stub.js"></script>
<script type="text/javascript" src="getLastInfoStub.js"></script>
<odin:MDParam></odin:MDParam>
</head>

<body>
<odin:base>


<odin:form action="/com/insigma/siis/local/module/ruralmgmt/insurereg3/SaveAction.do?method=save" method="post">
<table>	
	<tr>
		<td height="26" >&nbsp;</td>
	</tr>
</table>

<tags:BasicEmpInfo onPersonSelected="doSelect" onPersonCleared="doReset"/>

<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar isLast="true" text="保存(<U>S</U>)"  handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>

<odin:hidden property="aac001"/>
<odin:hidden property="aaz159"/><!-- 人员参保关系ID -->
<!--<odin:hidden property="aaz001"/> 单位ID 
--><odin:hidden property="aae135"/><!-- 人员证件编码 -->
<odin:hidden property="aac003"/><!-- 人员姓名 -->
<odin:hidden property="aac006"/><!-- 人员姓名 -->
<odin:hidden property="aac004"/><!-- 人员姓名 -->
<tags:SysParam/>
<odin:groupBox title="单位查询">
			<table width="97%" border="0" cellpadding="0" cellspacing="0">
				<tr>
					<tags:BasicCorpInfoSimple selectSuccess="getUnitsInsureInfo" selectFailure="orgSearch" dispWidth="520"/>
			   </tr>
		    </table>
	    </odin:groupBox>
<odin:groupBox title="录入标志 ">
			<table width="97%" border="0" cellpadding="0" cellspacing="0">
			   <tr>
			   		<odin:textEdit property="erz002" label="档案编号" size="100" required="true"></odin:textEdit>
			   		<odin:hidden property="saveData"/>
			   		<!--<odin:textEdit property="erz003" label="入录时间(如:20170701)"></odin:textEdit>
			   		<odin:select property="erz001" label="类型" codeType="ERZ001" ></odin:select>
			   --></tr>
		    </table>
	    </odin:groupBox>

<table width="98%" align="center">
<!--<tr>
	<td>
		<odin:groupBox title="缴费信息">
			<table border="0" id="myform" align="center" width="100%"  cellpadding="0" cellspacing="0">
   			<tr> 
      			<odin:numberEdit property="aae022" label="个人缴费金额"   value='0'  />
      			<odin:numberEdit  property="aae024"  label="集体缴费金额"   value='0'/>
   			</tr>
   			 <tr> 
      			<odin:textEdit property="enc110" label="老农保编号"/>
      			<odin:hidden property="eae045"  />
       			<odin:hidden property="aae058"  />     			
      				      
				<odin:dateEdit property="eae046" label="缴费日期" format="Ymd" onchange="checkAae046(this)"></odin:dateEdit>
   			</tr>
			</table>
		</odin:groupBox> 
	</td>
</tr>

-->
<tr>
	<td>
	<!--
		<odin:toolBar property="myToolBar">
	<odin:fill></odin:fill>
	<odin:buttonForToolBar text="增加" handler="add" tooltip="增加行数据"></odin:buttonForToolBar>
	<odin:separator />
	<odin:buttonForToolBar text="删除" isLast="true" handler="del" tooltip="删除行数据"></odin:buttonForToolBar>
</odin:toolBar>
 -->
 <odin:editgrid property="grid1" topBarId="myToolBar" title="农保人员缴费信息"  autoFill="false" 
       url="/common/pageQueryAction.do?method=query"  forceNoScroll="false" width="780"  afteredit="aftereditor" >
	
		<odin:gridJsonDataModel>
		<odin:gridDataCol name="aaz223"></odin:gridDataCol>	
		<odin:gridDataCol name="aac001"></odin:gridDataCol>
		<odin:gridDataCol name="aae022"></odin:gridDataCol>
		<odin:gridDataCol name="aae024"></odin:gridDataCol>
		<odin:gridDataCol name="eae045"></odin:gridDataCol>
		<odin:gridDataCol name="aae058"></odin:gridDataCol>
		<odin:gridDataCol name="enc110"></odin:gridDataCol>
		<odin:gridDataCol name="eae046" isLast="true"></odin:gridDataCol>
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
		<odin:gridRowNumColumn></odin:gridRowNumColumn>
		<odin:gridColumn dataIndex="aaz223" hidden="true"></odin:gridColumn>
		<odin:gridColumn dataIndex="aac001" hidden="true"></odin:gridColumn>
		<odin:gridColumn dataIndex="aae022" header="个人应缴金额" width="80" edited="true" editor="text" ></odin:gridColumn>
		<odin:gridColumn dataIndex="aae024" header="财政应拨款金额" width="80" edited="true" editor="text" ></odin:gridColumn>
		<odin:gridColumn dataIndex="eae045" header="管理费" width="80" hidden="true" edited="true" editor="text"></odin:gridColumn>
		<odin:gridColumn dataIndex="aae058" header="总金额" width="80" edited="true" editor="text"></odin:gridColumn>
		<odin:gridColumn dataIndex="enc110" header="老农保编号" width="80" edited="true" editor="text"></odin:gridColumn>			
		<odin:gridColumn dataIndex="eae046" header="缴费日期"  width="180" isLast="true" edited="true" editor="text"></odin:gridColumn>
	</odin:gridColumnModel>
	<odin:gridJsonData>{data:[]}</odin:gridJsonData>
	</odin:editgrid>
	</td>
	</tr>
	
</table>

</odin:form>
</odin:base>
</body>
</html>

