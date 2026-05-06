<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>城乡居民养老转土地流转</title>
<odin:head/>

<script type="text/javascript" src="SuburbiaToLandtrans.js"></script>
<script type="text/javascript" src="loadBasicMessageStub.js"></script>
<script type="text/javascript" src="calculateBenefitStub.js"></script>

<odin:MDParam></odin:MDParam>
</head>

<body>
<odin:base>

<odin:keyMap property="testAddKey">
    <odin:keyMapItem key="W" alt="true"  fn="odin.openOpLogList"></odin:keyMapItem>
	<odin:keyMapItem key="C" alt="true"  fn="doCount"></odin:keyMapItem>
	<odin:keyMapItem key="S" alt="true"  fn="save" isLast="true"></odin:keyMapItem>
</odin:keyMap>


<odin:form action="/com/insigma/siis/local/module/suburbiamgmt/suburbiatolandtrans/SaveAction.do?method=save" method="post">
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
	<odin:buttonForToolBar  text="计算(<U>C</U>)"  handler="doCount" iconCls="iconToolBarBtnCompute"/>
	<odin:buttonForToolBar isLast="true" text="保存(<U>S</U>)"  handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>

<odin:hidden property="aac001"/>
<odin:hidden property="aaz159"/><!-- 人员参保关系ID -->
<odin:hidden property="aae135"/><!-- 人员证件编码 -->
<odin:hidden property="aac003"/><!-- 人员姓名 -->
<odin:hidden property="eac070"/><!-- 人员状态 -->

<tags:SysParam/>

<table width="98%" align="center">
<odin:tabLayOut/>
<tr>
	<td>
		<odin:groupBox title="变动信息">
			<table border="0" id="myform4" align="center" width="100%"  cellpadding="0" cellspacing="0">
   			<odin:tabLayOut/>
   			<tr>
     			<tags:BasicCorpInfoSimple selectSuccess="doChange"/>
  	 		</tr>
   			<tr>
   				<odin:dateEdit property="eac061" label="变动年月" format="Ym" required="true" onchange="eac061Change()" readonly="true"/>
      			<odin:select property="eac060" label="变动原因" required="true" codeType="eac060" filter="aaa105='6004'"></odin:select>
   				<td></td><td></td>
   			</tr>
   			<tr>
	  			<odin:textEdit property="aae013" label="备注" colspan="6" size="127"/>
   			</tr>
			</table>
		</odin:groupBox> 
	</td>
</tr>
<tr>
	<td>
		<odin:groupBox title="账户信息">
			<table border="0" id="myform5" align="center" width="100%"  cellpadding="0" cellspacing="0">
   			<odin:tabLayOut/>
   			<tr> 
      			<odin:numberEdit property="eac046" label="个人帐户储存额" readonly="true" decimalPrecision="2" />
	  			<odin:numberEdit property="aae019" label="本金" decimalPrecision="2" readonly="true"  />	 
	  			<odin:numberEdit property="aae239" label="利息" decimalPrecision="2" readonly="true"  />
   			</tr>
			</table>
		</odin:groupBox> 
	</td>
</tr>
<tr>
	<td>
		<odin:groupBox title="退休信息">
			<table id="aaa" style="display: none;" border="0" align="center" width="100%"  cellpadding="0" cellspacing="0">
			<odin:tabLayOut/>
   				<tr>  
   					<odin:dateEdit property="aic162" label="退休时间" readonly="true" size="23"/>
		    		<odin:dateEdit property="eae007" label="待遇享受开始年月" format="Ym" readonly="true" size="23"/>
		   			<odin:numberEdit property="aic165" label="退休个人账户总额" readonly="true" decimalPrecision="2" size="23"/>
   				</tr>
			</table>
			<table id="bbb" style="display: none;" width="100%">
				<tr>
					<td width="375" align="left" valign="top">
						<div id="grid1"></div>
					</td>			
					<td align="left" valign="top">
						<div id="grid2"></div>
					</td>
				</tr>
			</table>
		</odin:groupBox> 
	</td>
</tr>
</table>

<odin:editgrid property="list" applyTo="grid1" title="城乡居民养老待遇" height="150" width="375" sm="row">
	<odin:gridDataModel>
 			<odin:gridDataCol name="aaa036" />
			<odin:gridDataCol name="aaa037"/>
			<odin:gridDataCol name="aae019" isLast="true"/>
	</odin:gridDataModel>
	<odin:gridColumnModel>
			<odin:gridColumn header="待遇项目代码" width="100" dataIndex="aaa036" />
			<odin:gridColumn header="待遇项目名称" width="150" dataIndex="aaa037" />
			<odin:gridColumn header="待遇金额" width="100" dataIndex="aae019" isLast="true" />
	</odin:gridColumnModel>
	<odin:gridJsonData>
		{
       		data:[]
   		}
	</odin:gridJsonData>		
</odin:editgrid>

<odin:editgrid property="list1" applyTo="grid2" title="土地流转待遇" height="150" width="375" sm="row" >
	<odin:gridDataModel>
 			<odin:gridDataCol name="aaa036" />
 			<odin:gridDataCol name="aaa037" />
 			<odin:gridDataCol name="aae019" isLast="true"/>
	</odin:gridDataModel>
	<odin:gridColumnModel>
 			<odin:gridColumn header="待遇项目代码" width="100" dataIndex="aaa036" />
			<odin:gridColumn header="待遇项目名称" width="150" dataIndex="aaa037" />
			<odin:gridColumn header="待遇金额" width="100" dataIndex="aae019" isLast="true" />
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

<tags:SysCalControl/>

