<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>退休人员基本信息变更</title>
<odin:head/>


<script type="text/javascript" src="RetireesInformationChange.js"></script>
<script type="text/javascript" src="loadBasicMessageStub.js"></script>

<odin:MDParam></odin:MDParam>
</head>

<body>
<odin:base>

<odin:keyMap property="testAddKey">
    <odin:keyMapItem key="W" alt="true"  fn="odin.openOpLogList"></odin:keyMapItem>
	<odin:keyMapItem key="C" alt="true"  fn="doCount"></odin:keyMapItem>
	<odin:keyMapItem key="S" alt="true"  fn="save" isLast="true"></odin:keyMapItem>
</odin:keyMap>
<table>
	<tr>
		<td height="26" >&nbsp;</td>
	</tr>
</table>
<tags:BasicEmpInfo onPersonSelected="doSelect" onPersonCleared="doReset"/>
<odin:form action="/com/insigma/siis/local/module/suburbiamgmt/retireesinformationchange/SaveAction.do?method=save" method="post">
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar isLast="true" text="保存(<U>S</U>)"  handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>

<odin:groupBox title="特殊人员录入" >
			
	 		<odin:tabLayOut/>
	 			<tr>
	 		 		<td>
	 		 			<table cellpadding="0" cellspacing="0" width="">
		   			 	<odin:tabLayOut/>
		   			 	 	<tr>
						   	 <tags:BasicCorpInfoSimple  dispWidth="400" required="true"/>
						    </tr>
		   			 		<tr>
		   			 			<odin:dateEdit property="eae007" label="退休时间" format="Ym" readonly="true"/>
		   						<odin:dateEdit property="eae008" label="享受开始时间" format="Ym" readonly="true"/>
		   					</tr>
		   					<tr>
		   					
		   						<odin:textEdit property="aae013" label="备注" colspan="6" width="685"/>
		   						<odin:hidden property="aaz159"/>
		   						<odin:hidden property="aac001"/>
		   						<odin:hidden property="aae135"/><!-- 人员证件编码 -->
								<odin:hidden property="aac003"/><!-- 人员姓名 -->	
		   					</tr>
		   					
		   				</table>
		   			</td>
		   	 	</tr>
		   	 
		</odin:groupBox>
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
		   						<odin:select property="aae145" label="支付方式" codeType="aae145" required="true" filter="aaa102='11'" value="11" readonly="true"/>
		   						<odin:select property="aae008" label="发放银行" codeType="aae008" size="24" />
		   						<odin:textEdit property="aae010" label="银行帐号" />
		   					</tr>
		   				</table>
		   			</td>
		   	 	</tr>
		   	 
		   	
		   		<tr>
		   			<td>
		   		 		<table id="ccc" style="display: none;" cellpadding="0" cellspacing="0" width="100%">
		   	 	 		<odin:tabLayOut/>
		   	 	 			<tr>
		   	 	 				<odin:select property="eae021"label="与参保人关系" codeType="eae021" size="23" onchange="eae021Change"/>
		   						<odin:textEdit property="aae133" label="领取人姓名" />
		   						<odin:textEdit property="aae136" label="证件号码" />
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
	<td>		   
		<odin:groupBox title="联系方式信息" >
			<table width="100%"  cellpadding="0" cellspacing="0" >
				<odin:tabLayOut/>
 	 	 			<tr>
 						<odin:textEdit property="aae005" label="联系电话"></odin:textEdit>
 						<odin:textEdit property="aae006" label="地址" />
 						<odin:numberEdit property="aae007" label="邮编" maxlength="6"></odin:numberEdit>
 					</tr>
 					<tr>
 						<odin:textEdit property="eic021" label="修改原因"  colspan="6"  width="685"/>
 					</tr>
			</table>
		
		</odin:groupBox>
	</td>
</tr>
</odin:form>
</odin:base>
</body>
</html>

<tags:SysCalControl/>

