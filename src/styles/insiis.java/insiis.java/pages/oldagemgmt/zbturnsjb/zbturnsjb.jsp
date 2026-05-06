<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>职工养老转城乡居民养老</title>
<odin:head/>
<script type="text/javascript" src="zbturnsjb.js"></script>
<script type="text/javascript" src="getAc70BassStub.js"></script>
<script type="text/javascript" src="getReciAccStub.js"></script>
<odin:MDParam></odin:MDParam>
</head>

<body>
<odin:base>

<odin:keyMap property="testAddKey">
    <odin:keyMapItem key="W" alt="true"  fn="odin.openOpLogList"></odin:keyMapItem>
	<odin:keyMapItem key="S" alt="true"  fn="save" isLast="true"></odin:keyMapItem>
</odin:keyMap>

<odin:form action="/com/insigma/siis/local/module/oldagemgmt/zbturnsjb/SaveAction.do?method=save" method="post">	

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
	<odin:opLogButtonForToolBar/>	<odin:buttonForToolBar isLast="true" text="保存(<U>S</U>)"  handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>

<odin:hidden property="aac001"/>
<odin:hidden property="aaz001"/><!-- 单位ID -->
<odin:hidden property="aae135"/><!-- 人员证件编码 -->
<odin:hidden property="aac003"/>

<tags:SysParam/>

<table width="98%" align="center">
<tr>
	<td>
		<odin:groupBox title="变动信息">
			<table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
   			<tr> 
      			<odin:select property="eac060" label="折算原因" required="true" codeType="eac060" filter="aaa105='6003'" value="600303" ></odin:select>
	  			<odin:dateEdit property="aac177" label="折算年月" format="Ym" required="true" onchange="eac061Change()"/> 
   				<odin:textEdit property="aac181" label="备注"/>
   			</tr>
			</table>
		</odin:groupBox> 
	</td>
</tr>
<tr>
	<td>
		<odin:groupBox title="账户信息">
			<table border="0" id="myform2" align="center" width="100%"  cellpadding="0" cellspacing="0">
   			<tr>       			
   				<odin:numberEdit property="eic007_1" label="个人账户" decimalPrecision="2"  readonly="true" />	
	  			<odin:numberEdit property="eac048_1" label="补贴账户" decimalPrecision="2"  readonly="true" />	
	  			<odin:numberEdit property="eac046_1" label="支付总额" decimalPrecision="2"  readonly="true" />	
	  			<odin:hidden property="eic007"/>
	  			<odin:hidden property="eac048"/>
	  			<odin:hidden property="eac046"/>
	  			
   			</tr>
   			<tr> 
      			<odin:numberEdit property="aac182_1" label="缴费年限补贴" decimalPrecision="2"  readonly="true" />
      			
	  			<odin:numberEdit property="aac178_1" label="可折算金额" decimalPrecision="2"  readonly="true" />	
	  			<odin:numberEdit property="aac183_1" label="可退余额" decimalPrecision="2"  readonly="true" />	
	  			<odin:hidden property="aac182"/>
	  			<odin:hidden property="aac178"/>
	  			<odin:hidden property="aac183"/>
	  			
   			</tr>
   			<tr> 
   				<odin:numberEdit property="aac180" label="折算月标准" decimalPrecision="2"  readonly="true" />	
		   		<odin:numberEdit property="aac179" label="折算月数" decimalPrecision="2"  readonly="true" />	
		  
   			</tr>
			</table>
		</odin:groupBox> 
	</td>
</tr>
<tr>
	<td>
		<odin:groupBox title="支付信息" >
			<table width="100%"  cellpadding="0" cellspacing="0" >
	 		<odin:tabLayOut/>
	 			<tr>
	 		 		<td>
	 		 			<table cellpadding="0" cellspacing="0" width="100%">
		   			 	<odin:tabLayOut/>
		   			 		<tr>
		   						<odin:select property="aae145" label="支付方式" codeType="AAE145" filter="aaa102='21'" required="true" value='21'/>
		   						<td></td><td></td>
		   						<td></td><td></td>
		   					</tr>
		   				</table>
		   			</td>
		   	 	</tr>
		   		<tr>
		   			<td>
		   		 		<table id="ccc" style="display:'';" cellpadding="0" cellspacing="0" width="100%">
		   	 	 		<odin:tabLayOut/>
		   	 	 			<tr>
		   	 	 				<odin:select property="eae021"label="与参保人关系" codeType="eae021"  size="23" onchange="eae021Change" />
		   						<odin:textEdit property="aae133" label="领取人姓名" />
		   						<odin:textEdit property="aae136" label="证件号码" onchange="aae136change()"/>
		   					</tr>
		   				</table>	
		   			</td>	
		   		</tr>
		   		
		   		<tr>
		   			<td>	
		   		 		<table id="aaa" style="display:'';" cellpadding="0" cellspacing="0" width="100%">
		   			 	<odin:tabLayOut/>
		   			 		<tr>
		   						<odin:select property="aae008" label="发放银行"codeType="aae008" size="24" />
		   						<odin:textEdit property="aae010" label="银行帐号" />
		   						<odin:textEdit property="aae005" label="领取人电话" />
		   						<td></td><td></td>
		   					</tr>	
		   				</table>
		   			</td>
		   		</tr>
		   		
		   		<tr>
		   			<td>	
		   		 		<table id="ddd" style="display:'';" cellpadding="0" cellspacing="0" width="100%">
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

</table>
<script>
	Ext.onReady(function(){	
		aae145Change();
	});
</script>
</odin:form>
</odin:base>
</body>
</html>

