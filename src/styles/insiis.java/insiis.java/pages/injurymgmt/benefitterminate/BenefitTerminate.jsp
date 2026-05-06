<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>工伤待遇终止</title>
<odin:head/>

<script type="text/javascript" src="BenefitTerminate.js"></script>
<script type="text/javascript" src="loadBasicMessageStub.js"></script>
<script type="text/javascript" src="calculateBenefitStub.js"></script>
<script type="text/javascript" src="getBankAccountInfoStub.js"></script>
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

<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar  text="计算(<U>C</U>)"  handler="doCount" iconCls="iconToolBarBtnCompute"/>
	<odin:buttonForToolBar isLast="true" text="保存(<U>S</U>)"  handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>
<odin:form action="/com/insigma/siis/local/module/injurymgmt/benefitterminate/SaveAction.do?method=save" method="post">
<odin:hidden property="aac001"/>
<odin:hidden property="aaz159"/><!-- 人员参保关系ID -->
<odin:hidden property="aaz127"/><!-- 工伤认定ID -->
<odin:hidden property="aaz001"/><!-- 单位ID -->
<odin:hidden property="aab001"/><!-- 单位编码 -->
<odin:hidden property="aab004"/><!-- 单位名称 -->
<odin:hidden property="eic015"/><!-- 扣除金额 -->
<odin:hidden property="aic250"/><!-- 抚恤金 -->
<tags:SysParam/>

<table width="98%" align="center">
<tr>
	<td>
		<odin:groupBox title="工伤信息">
			<table border="0" align="center" width="100%"  cellpadding="0" cellspacing="0">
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
</table>

<table width="98%" align="center">
<tr>
	<td>
		<odin:groupBox title="变动信息">
			<table border="0" id="myform4" align="center" width="100%"  cellpadding="0" cellspacing="0">
   			<tr> 
      			<odin:select property="eac060" label="终止原因" required="true" codeType="eac060" filter="aaa105='3003'"></odin:select>
	  			<odin:dateEdit property="eac061" label="终止年月" format="Ym" required="true" onchange="eac061Change()"/> 
	  			<odin:textEdit property="localavg" label="市平工资" readonly="true" />
   			</tr>
   			<tr>
   				<odin:textEdit property="eac046" label="支付金额" readonly="true" />
      			<odin:textEdit property="aae013" label="备注" colspan="6" width="418"/>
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
		   	 	 				<odin:select property="eae021"label="与参保人关系" codeType="eae021" size="23" onchange="eae021Change"/>
		   						<odin:textEdit property="aae133" label="领取人姓名" />
		   						<odin:textEdit property="aae136" label="证件号码" />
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
		   						<odin:textEdit property="aae010" label="银行帐号" onchange="aae010Change()" />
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
		   					<!--<tr>
		   						<odin:select property="eae055" label="所在省" codeType="eae055" onchange="eae055Change" size="24"/>
		   						<odin:select property="eae056" label="所在市" codeType="eae056" size="24"/>
		   						<td></td><td></td>
		   					</tr>	-->
		   				</table>
		   			</td>
		   		</tr>
		   		
		   	</table>
		</odin:groupBox>
	</td>
</tr>
</table>


<!--<table width="98%" align="center" >      

<odin:editgrid property="list" title="工伤定期待遇项目" width="775" height="150">
<odin:gridDataModel>
  <odin:gridDataCol name="aaa036" />
  <odin:gridDataCol name="aaa037" />
  <odin:gridDataCol name="aae019" isLast="true"/>
</odin:gridDataModel>
<odin:gridColumnModel>
  <odin:gridColumn id="PRJNO" header="待遇项目编码" width="160" dataIndex="aaa036" />
  <odin:gridColumn  header="待遇项目名称" dataIndex="aaa037"width="100" />  
  <odin:gridColumn  header="待遇金额" dataIndex="aae019" width="100" isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>
	
</odin:editgrid>
</table>

--></odin:form>
</odin:base>
</body>
</html>

