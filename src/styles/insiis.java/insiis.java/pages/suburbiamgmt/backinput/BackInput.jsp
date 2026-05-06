<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>城乡居民养老档案变更</title>
<odin:head/>
<script type="text/javascript" src="BackInput.js"></script>
<script type="text/javascript" src="loadBasicMessageStub.js"></script>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>

<odin:keyMap property="testAddKey">
    <odin:keyMapItem key="W" alt="true"  fn="odin.openOpLogList"></odin:keyMapItem>
	<odin:keyMapItem key="S" alt="true"  fn="save" isLast="true"></odin:keyMapItem>
</odin:keyMap>
<odin:form action="/com/insigma/siis/local/module/suburbiamgmt/backinput/SaveAction.do?method=save" method="post">

<table>
	<tr>
		<td height="26" >&nbsp;</td>
	</tr>
</table>

<tags:SysParam/>
<tags:BasicEmpInfo onPersonSelected="doSelect" onPersonCleared="doReset"/>

<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar isLast="true" text="保存(<U>S</U>)"  handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>

<table width="98%" align="center">
 	<tr>
				<td>
				   <odin:groupBox title="退休信息" >
					   	<table width="100%"  cellpadding="0" cellspacing="0" >
					   	<odin:tabLayOut/>
					   	<tr>
					   	 <tags:BasicCorpInfoSimple  dispWidth="246" required="true" selectSuccess="doChange"/>
					   	</tr>
					   	<tr>
							<odin:select property="aab301" label="所属行政区代码" codeType="AAB301" editor="false"  readonly="true"
							 onchange="getEab009()"/>
							<odin:select property="eab009" label="所属镇/街道" codeType="EAB009" editor="false"   readonly="true"/>
							<odin:select property="eab030" label="所属社区/村"  codeType="EAB030" editor="false"  readonly="true"/>
								
						</tr>
						<tr>
							<odin:select property="aac013" label="户口性质"   codeType="AAC013"  />
					    		<odin:dateEdit property="aic162" label="退休时间"  readonly="true" width="143" />
					    
					   	</tr>
					   </table>
					</odin:groupBox>
				</td>
			</tr>
  <tr>
    <td>
	  <odin:groupBox title="扣回信息">
		<table align="center" width="100%"  cellpadding="0" cellspacing="0">
  		<odin:tabLayOut/>
  		
  			<tr> 
  			
  				<odin:numberEdit property="aae019" label="扣回金额" onchange="eic0071Change()" required="true"/>
  				<odin:textEdit property="aae013" label="备注" colspan="6" size="75"/>
  			</tr>
  		
  			
  		</table>
     </odin:groupBox>     
   </td>
  </tr>	
<odin:hidden property="aac001"/>
</table>
  
</odin:form>
</odin:base>
</body>
</html>

