<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>工伤等级变更</title>
<odin:head/>

<script type="text/javascript" src="RankAlter.js"></script>
<script type="text/javascript" src="loadBasicMessageStub.js"></script>
<script type="text/javascript" src="calculateAverageSalaryStub.js"></script>
<script type="text/javascript" src="calculateBenefitStub.js"></script>
<script type="text/javascript" src="checkAlreadyConfirmStub.js"></script>
<script type="text/javascript" src="getBankAccountInfoStub.js"></script>
<script type="text/javascript" src="loadCompanyInfoStub.js"></script>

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
<odin:form action="/com/insigma/siis/local/module/injurymgmt/rankalter/SaveAction.do?method=save" method="post">
<odin:hidden property="aac001"/>
<odin:hidden property="aaz159"/><!-- 人员参保关系ID -->
<odin:hidden property="aaz001"/><!-- 单位ID -->
<odin:hidden property="aab001"/><!-- 单位编码 -->
<odin:hidden property="aab004"/><!-- 单位名称 -->
<odin:hidden property="aaz127"/><!-- 工伤认定ID -->
<odin:hidden property="alc020"/><!-- 工伤发生时间 -->
<odin:hidden property="alc034old"/><!-- 伤残等级鉴定日期 -->
<odin:hidden property="elc013old"/><!-- 护理依赖等级鉴定日期 -->
<odin:hidden property="aae135"/><!-- 人员证件编码 -->
<odin:hidden property="aac003"/><!-- 人员姓名 -->
<odin:hidden property="aac006"/><!-- 出生日期 -->
<odin:hidden property="aac004"/><!-- 性别 -->

<tags:SysParam/>

<table width="98%" align="center">
  <tr>
    <td>
    	<odin:groupBox title="工伤等级变更">
			<table align="center" width="100%" cellpadding="0" cellspacing="0">
			<odin:tabLayOut/>
		   		<tr>
		     		<odin:select property="elc008" label="原伤残等级" codeType="ala040" readonly="true" />   
			 		<odin:select property="ala040" label="新伤残等级" required="true" codeType="ala040" onchange="ala040Change"/>
					<odin:dateEdit property="alc034s" label="新伤残等级鉴定日期"  onchange="alc034Change(this)"/>
		   		</tr>
		   		<tr>
		     		<odin:select property="elc009" label="原护理等级" codeType="alc060" readonly="true" />   
			 		<odin:select property="alc060" label="新护理等级" required="true" codeType="alc060" onchange="doChange"/>
			 		<odin:dateEdit property="elc013s" label="新护理等级鉴定日期"  onchange="elc013Change(this)"/>
		   		</tr>
		   		<tr>	
		   	 		<odin:numberEdit property="elc001" label="缴费基数" onchange="doChange()"/>  
		   	 		<odin:numberEdit property="eac046" label="支付总额" readonly="true"/> 
		   	 		<odin:dateEdit property="eae007" label="待遇享受开始年月" format="Ym" required="true" onchange="eae007Change()" />	
		   			<odin:hidden property="eae007s"/><!-- 原待遇享受开始年月 -->
		   		</tr>
		   		<tr>
		   			<odin:textEdit property="aae013" label="备注" colspan="4" width="395"/>
		   	 		<odin:dateEdit property="eae008" label="待遇享受终止年月" format="Ym" onchange="eae008Change()" />
		   	 	</tr>
			</table>
     	</odin:groupBox>      
   	</td>
  </tr>
  
  <tr>
	<td>		   
		<odin:groupBox title="支付信息变更" >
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
		   						<odin:select property="aae008" label="发放银行"codeType="aae008" size="24" />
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
		   					<!--<tr>
		   						<odin:select property="eae055" label="所在省" codeType="eae055" onchange="eae055Change" size="24"/>
		   						<odin:select property="eae056" label="所在市" codeType="eae056" size="24"/>
		   						<td></td><td></td>
		   					</tr>-->
		   				</table>
		   			</td>
		   		</tr>
		   		
		   	</table>
		</odin:groupBox>
	</td>
</tr>
  
</table>

<table width="98%" align="center" >      
<odin:editgrid property="list" title="工伤定期待遇项目" height="170" >
<odin:gridDataModel>
  <odin:gridDataCol name="aaa036" />
  <odin:gridDataCol name="aaa037" />
  <odin:gridDataCol name="aae019" />
  <odin:gridDataCol name="eac062" />
  <odin:gridDataCol name="eac063" isLast="true"/>
</odin:gridDataModel>
<odin:gridColumnModel>
  <odin:gridColumn id="yes" header="待遇项目代码" width="70" dataIndex="aaa036" />
  <odin:gridColumn  header="待遇项目名称" dataIndex="aaa037"width="70" />  
  <odin:gridColumn  header="待遇金额" dataIndex="aae019" width="70" />
  <odin:gridColumn  header="补发月数" dataIndex="eac062" width="70" />
  <odin:gridColumn  header="补发金额" dataIndex="eac063" width="70" isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>		
</odin:editgrid>
</table>


</odin:form>
</odin:base>
</body>
</html>

