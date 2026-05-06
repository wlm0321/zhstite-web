<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>工伤人员档案变更</title>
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
<odin:form action="/com/insigma/siis/local/module/injurymgmt/archivesalter/SaveAction.do?method=save" method="post">
<odin:hidden property="aac001"/>
<odin:hidden property="aaz159"/><!-- 人员参保关系ID -->
<tags:SysParam/>

<table width="98%" align="center">
  <tr>
    <td>
     <odin:groupBox title="工伤信息">
		<table align="center" width="100%"  cellpadding="0" cellspacing="0">
		<odin:tabLayOut/>
		   <tr> 
		   	 <odin:dateEdit property="alc020" label="工伤发生时间" required="false" readonly="true" /> 
   			 <odin:select property="ala040" label="伤残等级" required="false" codeType="ala040" readonly="true"/> 
   			 <odin:select property="alc060" label="护理依赖等级" required="false" codeType="alc060" readonly="true"/>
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
  				
  				<odin:textEdit property="aac010" label="户口所在地" maxlength="100" />
  			</tr>
			<tr>
				
				<odin:select property="aab301" label="所属行政区代码" codeType="AAB301" editor="false" onchange="getEab009()"/>
				<odin:select property="eab009" label="所属镇/街道" codeType="EAB009" editor="false" onchange="getEab030()"/>
				<odin:select property="eab030" label="所属社区/村"  codeType="EAB030" editor="false" />
			</tr>
				
			<tr>
				<odin:textEdit property="aae159" label="联系电子邮箱" onchange="CheckEmail()" />
			<td colspan="2" align="center">
			<table>
				<tr>
				   <odin:textEdit property="aae005_1" label="联系电话"    onchange="checkPhone_gu2()"/>
						<!--<td nowrap>-</td>
						<odin:numberEdit property="aae005_2" maxlength="8" size="10"  onchange="checkPhone_gu2()"/>
					--></tr>
				</table>
			</td>
				<odin:numberEdit property="eac101" label="手机" maxlength="11" onchange="checkPhone_shou()" />
			</tr>
			<tr>
				<odin:textEdit property="aae007" label="邮政编码" maxlength="6" onchange="CheckAae007()" />
				<odin:textEdit property="aae006" label="地址" maxlength="100" size="" colspan="4" />
			</tr>
			<tr>
				<odin:textEdit property="aae013" label="备注" size="124" colspan="8"/>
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
		   						<odin:select property="aae145" label="支付方式" codeType="aae145" required="true" filter="aaa102 in('11','12')" onchange="aae145Change"/>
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

