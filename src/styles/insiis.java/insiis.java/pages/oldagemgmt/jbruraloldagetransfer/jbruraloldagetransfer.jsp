<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>农保转居保养老</title>
<odin:head/>

<script type="text/javascript" src="jbruraloldagetransfer.js"></script>
<script type="text/javascript" src="basicVerifyStub.js"></script>
<script type="text/javascript" src="calculateBenefitStub.js"></script>
<script type="text/javascript" src="getPersonInfoStub.js"></script>
<script type="text/javascript" src="checkgetPersonInfoStub.js"></script>
<script type="text/javascript" src="CountyearmStub.js"></script>
<script type="text/javascript" src="checkpeopleStub.js"></script>
<script type="text/javascript" src="doCountmStub.js"></script>
<script type="text/javascript" src="selectGirdStub.js"></script>

<odin:MDParam></odin:MDParam>
</head>

<body>
<odin:base>

<odin:keyMap property="testAddKey">
    <odin:keyMapItem key="W" alt="true"  fn="odin.openOpLogList"></odin:keyMapItem>
	<odin:keyMapItem key="C" alt="true"  fn="doCount"></odin:keyMapItem>
	<odin:keyMapItem key="S" alt="true"  fn="save" isLast="true"></odin:keyMapItem>
</odin:keyMap>


<odin:form action="/com/insigma/siis/local/module/oldagemgmt/jbruraloldagetransfer/SaveAction.do?method=save" method="post">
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
	<odin:buttonForToolBar  text="查询缴费(<U>C</U>)"  handler="seleGrid1" iconCls="iconToolBarBtnCompute"/>
	<odin:buttonForToolBar  text="计算(<U>C</U>)"  handler="doCount" iconCls="iconToolBarBtnCompute"/>
	<odin:buttonForToolBar isLast="true" text="保存(<U>S</U>)"  handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>

<odin:hidden property="aac001"/>
<odin:hidden property="aaz159"/><!-- 人员参保关系ID -->
<odin:hidden property="aaz001"/><!-- 单位ID -->
<odin:hidden property="aae135"/><!-- 人员证件编码 -->
<odin:hidden property="aac003"/><!-- 人员姓名 -->

<tags:SysParam/>

<table width="98%" align="center">
<tr>
	<td>
		<odin:groupBox title="变动信息">
			<table border="0" id="myform4" align="center" width="100%"  cellpadding="0" cellspacing="0">
   			<tr> 
      			<odin:numberEdit property="money_s" label="农保折算金额" required="false" ></odin:numberEdit>
	  			<odin:dateEdit property="eac061" label="折算年月" format="Ym" required="false" onchange="eac061Change()"/> 
   				<odin:textEdit property="aae013" label="备注"/>
   			</tr>
   			 <tr>
   				
      			<odin:numberEdit property="eac046" label="本金加利息总额" readonly="true"  />
      			<odin:dateEdit property="eac062" label="农保参保时间" format="Ymd" required="false" onchange="eac062Change()"/> 
   				   			<odin:dateEdit property="aae079" label="到账时间" value="20101231" format="Ymd" required="false" /> 
   			</tr>
   			
			</table>
		</odin:groupBox> 
	</td>
</tr>
<tr>
	<td>
		<odin:groupBox title="账户信息">
			<table border="0" id="myform5" align="center" width="100%"  cellpadding="0" cellspacing="0">
   			<tr> 
      			<odin:numberEdit property="year_s" label="可折算年限" readonly="true" />
      			<odin:numberEdit property="year_m" label="折算年标准" readonly="true" />	
	  		
	  			
	  			
   			</tr>
   			
			</table>
		</odin:groupBox> 
	</td>
</tr>


<tr>
	<td>
		<odin:toolBar property="myToolBar">
	<odin:fill></odin:fill>
	<odin:buttonForToolBar text="修改" handler="modify" tooltip="增加行数据"></odin:buttonForToolBar>
	<odin:separator />
	<odin:buttonForToolBar text="增加" handler="add" tooltip="增加行数据"></odin:buttonForToolBar>
	<odin:separator />
	<odin:buttonForToolBar text="删除" isLast="true" handler="del" tooltip="删除行数据"></odin:buttonForToolBar>
</odin:toolBar>
 <odin:editgrid property="grid1" topBarId="myToolBar" title="参保人员折算居保缴费记录" isFirstLoadData="false" autoFill="false"  forceNoScroll="false" width="780"   beforeedit="getRow" afteredit="aftereditor" >
	
		<odin:gridJsonDataModel>
		<odin:gridDataCol name="check"/>	
		<odin:gridDataCol name="aac001"></odin:gridDataCol>
		<odin:gridDataCol name="money_s"></odin:gridDataCol>
		<odin:gridDataCol name="eac061"></odin:gridDataCol>
		<odin:gridDataCol name="eac046"></odin:gridDataCol>
		<odin:gridDataCol name="eac062"></odin:gridDataCol>
		<odin:gridDataCol name="aae079"></odin:gridDataCol>
		<odin:gridDataCol name="year_s"></odin:gridDataCol>
		<odin:gridDataCol name="year_m"></odin:gridDataCol>
		<odin:gridDataCol name="aae013" isLast="true"></odin:gridDataCol>
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
		<odin:gridRowNumColumn></odin:gridRowNumColumn>
		<odin:gridColumn  header="selectall" gridName="grid1" dataIndex="check" editor="checkbox" edited="true" width="25"/>
		<odin:gridColumn dataIndex="aac001" hidden="true"></odin:gridColumn>
		<odin:gridColumn dataIndex="money_s" header="农保折算金额" width="80"  ></odin:gridColumn>
		<odin:gridColumn dataIndex="eac061" header="折算年月" width="60"   ></odin:gridColumn>
		<odin:gridColumn dataIndex="eac046" header="本金加利息总额" width="100"   ></odin:gridColumn>
		<odin:gridColumn dataIndex="eac062" header="农保参保时间" width="80"   ></odin:gridColumn>
		<odin:gridColumn dataIndex="aae079" header="到账时间" width="60"   ></odin:gridColumn>
		<odin:gridColumn dataIndex="year_s" header="可折算年限" width="80"  ></odin:gridColumn>
		<odin:gridColumn dataIndex="year_m" header="折算年标准" width="80"   ></odin:gridColumn>
		<odin:gridColumn dataIndex="aae013" header="备注"  width="180"   isLast="true"  ></odin:gridColumn>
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

