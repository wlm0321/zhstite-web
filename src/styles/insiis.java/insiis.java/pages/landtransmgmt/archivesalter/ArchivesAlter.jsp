<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>土地流转退休档案变更</title>
<odin:head/>

<script type="text/javascript" src="ArchivesAlter.js"></script>
<script type="text/javascript" src="loadBasicMessageStub.js"></script>
<script type="text/javascript" src="findCompanyCodeStub.js"></script>

<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>

<odin:keyMap property="testAddKey">
    <odin:keyMapItem key="W" alt="true"  fn="odin.openOpLogList"></odin:keyMapItem>
	<odin:keyMapItem key="S" alt="true"  fn="save" isLast="true"></odin:keyMapItem>
</odin:keyMap>

<odin:form action="/com/insigma/siis/local/module/landtransmgmt/archivesalter/SaveAction.do?method=save" method="post">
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

<tags:SysParam/>

<table width="98%" align="center">
  <tr>
	<td>
		<odin:groupBox title="土保退休信息">
			<table border="0" align="center" width="100%"  cellpadding="0" cellspacing="0">
			<odin:tabLayOut/>
   				<tr>  
   					<odin:dateEdit property="aic162_o" label="退休时间" readonly="true" />
		    		<odin:dateEdit property="eae007_o" label="待遇享受开始年月" format="Ym" readonly="true" />
		   			<odin:numberEdit property="aic165" label="个人账户总额" readonly="true" decimalPrecision="2" />
   				</tr> 
   				<tr> 
		    		<odin:numberEdit property="elc001" label="基础养老金" readonly="true"  />
		    		<odin:numberEdit property="elc002" label="个人账户养老金" readonly="true"  />
		    		<odin:numberEdit property="eic009" label="基本养老金" readonly="true"  />
		   		</tr>
			</table>
		</odin:groupBox> 
	</td>
  </tr>
  
  <tr>
    <td>
	  <odin:groupBox title="变更基本信息">
		<table align="center" width="100%"  cellpadding="0" cellspacing="0">
  		<odin:tabLayOut/>
  			<tr> 
  				<tags:BasicCorpInfoSimple selectSuccess="doChange" /> 
  				<odin:dateEdit property="aic162s" label="退休时间" required="true" onchange="aic162Change(this)"/>
  			</tr>
  			<tr>  
		    	<odin:dateEdit property="eae007" label="待遇享受开始年月" format="Ym" required="true" />
		   		<odin:textEdit property="aae013" label="备注"/>
   			</tr> 
  			
  			
  		</table>
     </odin:groupBox>     
   </td>
  </tr>		
  
  <tr>
    <td>
	  <odin:groupBox title="变更支付信息">
		<table align="center" width="100%"  cellpadding="0" cellspacing="0">
  		<odin:tabLayOut/>
   		   <tr>
	 		 		<td>
	 		 			<table cellpadding="0" cellspacing="0" width="100%">
		   			 	<odin:tabLayOut/>
		   			 		<tr>
		   						<odin:select property="aae145" label="支付方式" codeType="aae145" required="true" filter="aaa102 in('2','3')" onchange="aae145Change"/>
		   						<td></td><td></td>
		   						<td></td><td></td>
		   					</tr>
		   				</table>
		   			</td>
		   	 	</tr>
		   	 
		   		<tr>
		   			<td>	
		   		 		<table id="aaa" style="display: none;" cellpadding="0" cellspacing="0" width="100%">
		   			 	<odin:tabLayOut/>
		   			 		<tr>
		   						<odin:select property="aae008" label="发放银行" codeType="aae008" size="24"/>
		   						<odin:textEdit property="aae010" label="银行帐号" />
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
		</table>
     </odin:groupBox>     
   </td>
  </tr>
</table>

</odin:form>
</odin:base>
</body>
</html>

