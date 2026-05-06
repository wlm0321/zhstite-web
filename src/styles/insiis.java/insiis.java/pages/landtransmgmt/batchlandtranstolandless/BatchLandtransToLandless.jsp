<%@ page language="java" contentType="text/html; charset=GBK" pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>批量土地流转转被征地</title>
<odin:head/>

<script type="text/javascript" src="BatchLandtransToLandless.js"></script>
<script type="text/javascript" src="calculateBenefitStub.js"></script>
<script type="text/javascript" src="loadBasicMessageStub.js"></script>
<script type="text/javascript" src="corpInfoSearchStub.js"></script>

<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>

<odin:form action="/com/insigma/siis/local/module/landtransmgmt/batchlandtranstolandless/SaveAction.do?method=save" method="post">

<div id="btnToolBarDiv" style="height:0"></div>
<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
	<odin:textForToolBar text=""/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar text="查询(<U>Q</U>)"  handler="doQuery" iconCls="iconToolBarBtnQuery"/>
	<odin:buttonForToolBar text="计算(<U>C</U>)"  handler="doCount" iconCls="iconToolBarBtnCompute"/>
	<odin:buttonForToolBar text="保存(<U>S</U>)"  handler="save" iconCls="iconToolBarBtnSave" isLast="true"/>
</odin:toolBar>

<tags:SysParam/>

<odin:hidden property="aaz001s"/>

<table width="100%">
	<tr>
		<td>
			<odin:groupBox title="搜索信息">
				<table border="0" id="myform4" align="center" width="100%"  cellpadding="0" cellspacing="0">
   					<tr>
   			 			<tags:BasicCorpInfoSimple selectSuccess="doChange"/>
	   				</tr>
				</table>
			</odin:groupBox>
		</td>
	</tr>
	<tr>
		<td>
			<odin:groupBox title="变动信息">
				<table border="0" id="myform4" align="center" width="100%"  cellpadding="0" cellspacing="0">
   					<tr>
   			 			<odin:textIconEdit property="eab001s" label="单位编码" iconClick="openCopInfoQuerys" onchange="eab001sChange()"/>
						<odin:textEdit property="aae044s" label="单位名称" />
						<odin:select property="aaz289" label="缴费档次" required="true" codeType="aaz289" filter="aaa105='13'"/>
	   				</tr>
   					<tr> 
      					<odin:select property="eac060" label="变动原因" required="true" codeType="eac060" filter="aaa105='7005'"></odin:select>
	  					<odin:dateEdit property="eac061" label="变动年月" format="Ym" required="true" onchange="eac061Change()" readonly="true"/> 
   						<odin:textEdit property="aae013" label="备注" />
   					</tr>
   					<tr> 
      					<odin:numberEdit property="num" label="退还人数" readonly="true"/>
	  					<odin:numberEdit property="sal" label="退还总金额" readonly="true"/> 
   						<td></td><td></td>
   					</tr>
				</table>
			</odin:groupBox>
		</td>
	</tr>
	<tr>
		<td>		   
			<odin:groupBox title="支付方式信息" >
				<table width="100%"  cellpadding="0" cellspacing="0" >
		 		<odin:tabLayOut/>
		 			<tr>
		 		 		<td>
		 		 			<table cellpadding="0" cellspacing="0" width="100%">
			   			 	<odin:tabLayOut/>
			   			 		<tr>
			   						<odin:select property="aae145" label="支付方式" codeType="aae145" required="true" onchange="aae145Change"/>
			   						<td></td><td></td>
			   						<td></td><td></td>
			   					</tr>
			   				</table>
			   			</td>
			   	 	</tr>
			   		<tr>
			   			<td>
			   		 		<table id="bbb" style="display: none;" cellpadding="0" cellspacing="0" width="100%">
			   	 	 		<odin:tabLayOut/>
			   	 	 			<tr>
			   						<odin:textEdit property="eac014"label="收款人姓名"></odin:textEdit>
			   						<odin:textEdit property="eac015" label="收款人地址" />
			   						<odin:numberEdit property="eac016" label="收款人邮编" maxlength="6"></odin:numberEdit>
			   					</tr>
			   				</table>
			   			</td>	
			   		</tr>
			   		<tr>
			   			<td>	
			   		 		<table id="aaa" style="display: none;" cellpadding="0" cellspacing="0" width="100%">
			   			 	<odin:tabLayOut/>
			   			 		<tr>
			   						<odin:select property="aae008" label="发放银行" codeType="aae008" size="24" />
			   						<odin:textEdit property="aae010" label="银行帐号" />
			   						<td></td><td></td>
			   					</tr>	
			   				</table>
			   			</td>
			   		</tr>
			   		<tr>
			   			<td>	
			   		 		<table id="ddd" style="display: none;" cellpadding="0" cellspacing="0" width="100%">
			   			 	<odin:tabLayOut/>
			   					<tr>
			   						<odin:textEdit property="eaz049" label="开户银行" />
			   						<odin:textEdit property="aae009" label="开户名" />
			   						<td></td><td></td>
			   					</tr>	
			   				</table>
			   			</td>
			   		</tr>
				</table>
			</odin:groupBox>
		</td>
	</tr>
	<tr>
		<td width="780" height="270" align="left" valign="top">
			<div id="grid1"></div>
		</td>			
	</tr>		
</table>

<odin:gridSelectColJs name="eac070" codeType="eac070" ></odin:gridSelectColJs>

<odin:editgrid property="list" title="人员列表" applyTo="grid1" width="780" height="270" autoFill="false" beforeedit="doReady" sm="row">
	<odin:gridJsonDataModel>
		<odin:gridDataCol name="check" />
		<odin:gridDataCol name="aac001"/>
  		<odin:gridDataCol name="eac001"/>
		<odin:gridDataCol name="aac003" /> 
		<odin:gridDataCol name="aae135" />
		<odin:gridDataCol name="aaz159"/>
		<odin:gridDataCol name="aaz001"/> 
		<odin:gridDataCol name="eac070" /> 
		<odin:gridDataCol name="aae019" /> 
		<odin:gridDataCol name="aae239" /> 
		<odin:gridDataCol name="eac046" />   
		<odin:gridDataCol name="ezz003" isLast="true"/>
	</odin:gridJsonDataModel>
	<odin:gridColumnModel>
		<odin:gridRowNumColumn/>
		<odin:gridColumn  header="selectall" gridName="list" dataIndex="check" editor="checkbox" edited="true" width="25"/>
		<odin:gridColumn  header="" dataIndex="aac001" width="50" hidden="true" edited="false"/>
		<odin:gridColumn  header="社保编码"  dataIndex="eac001" width="100" edited="false"/>
  		<odin:gridColumn  header="姓名" dataIndex="aac003" width="60"/>
		<odin:gridColumn  header="证件号码" dataIndex="aae135" width="140"/>
  		<odin:gridColumn  header="" dataIndex="aaz159" width="50" hidden="true" edited="false"/>
  		<odin:gridColumn  header="" dataIndex="aaz001" width="50" hidden="true" edited="false"/>
  		<odin:gridColumn  header="人员状态" dataIndex="eac070" width="60" editor="select" codeType="eae055" edited="false"/>
  		<odin:gridColumn  header="本金" dataIndex="aae019" width="80" edited="false"/>
	  	<odin:gridColumn  header="利息" dataIndex="aae239" width="80" edited="false"/>
		<odin:gridColumn  header="个人账户总额" dataIndex="eac046" width="100" edited="false"/>
  		<odin:gridColumn  header="退还金额" dataIndex="ezz003" width="80" edited="false" isLast="true" />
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

