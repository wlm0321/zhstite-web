<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>农保个人档案变更</title>
<odin:head/>

<script type="text/javascript" src="RuralArchivesAlter.js"></script>
<script type="text/javascript" src="loadBasicMessageStub.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/ruralmgmt/benefitconfirm/personInfoSearchStub.js"></script>

<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>

<odin:keyMap property="testAddKey">
    <odin:keyMapItem key="W" alt="true"  fn="odin.openOpLogList"></odin:keyMapItem>
	<odin:keyMapItem key="S" alt="true"  fn="save" isLast="true"></odin:keyMapItem>
</odin:keyMap>

<odin:form action="/com/insigma/siis/local/module/ruralmgmt/ruralarchivesalter/SaveAction.do?method=save" method="post">
<table>
	<tr>
		<td height="26" >&nbsp;</td>
	</tr>
</table>

<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar isLast="true" text="保存(<U>S</U>)"  handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>

<odin:hidden property="aac001"/>
<odin:hidden property="aac006"/>

<tags:SysParam/>

<table width="98%" align="center">
  <tr>
	<td>
	   <odin:groupBox title="基本信息" >
		   	<table width="100%"  cellpadding="0" cellspacing="0" >
		   	<odin:tabLayOut/>
				<tr> 
					<odin:textIconEdit property="eac001" label="社保编码" iconClick="openPersonInfoQuery" onchange="eac001Change()"/>	
		    		<odin:textEdit property="aac003" label="姓名" readonly="true"/>
		    		<odin:select property="aac004" label="性别" codeType="aac004" readonly="true"/>
		   		</tr>
		   		<tr> 
		    		<odin:dateEdit property="aac006s" label="出生日期" readonly="true" />
		   			<odin:textEdit property="aae044s" label="单位名称" colspan="4" size="77" readonly="true"/>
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
  				<odin:textEdit property="aac003_n" label="姓名" required="true"/>
  				
  			</tr>
  			<tr>
  				<odin:dateEdit property="aa" label="退休时间"  required="true"/>
  				<odin:dateEdit property="aa2" label="享受开始时间"  required="true"/>
  				<odin:textEdit property="aae135_n" label="身份证号码" required="true"/>	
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
		   		 		<table id="ccc" style="display: none;" cellpadding="0" cellspacing="0" width="100%">
		   	 	 		<odin:tabLayOut/>
		   	 	 			<tr>
		   	 	 				<odin:select property="eae021"label="与参保人关系" codeType="eae021" size="23" onchange="eae021Change" required="true"/>
		   						<odin:textEdit property="aae133" label="领取人姓名" required="true"/>
		   						<odin:textEdit property="aae136" label="证件号码"  required="true"/>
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
		   						<odin:textEdit property="aae010" label="银行帐号" onchange="aae010Change()" required="true"/>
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
		   						<odin:textEdit property="eaz049" label="开户银行" onchange="aae010Change()" />
		   						<odin:textEdit property="aae009" label="开户名" onchange="aae010Change()" />
		   						<td></td><td></td>
		   					</tr>
		   					<tr>
		   						<odin:select property="eae055" label="所在省" codeType="eae055" onchange="eae055Change" size="24"/>
		   						<odin:select property="eae056" label="所在市" codeType="eae056" size="24"/>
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

</odin:form>
</odin:base>
</body>
</html>

