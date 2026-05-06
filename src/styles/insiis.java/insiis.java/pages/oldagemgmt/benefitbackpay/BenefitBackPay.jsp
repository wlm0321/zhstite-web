<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>养老收回</title>
<odin:head/>

<script type="text/javascript" src="BenefitBackPay.js"></script>
<script type="text/javascript" src="loadBasicMessageStub.js"></script>
<script type="text/javascript" src="getItemsDetailsStub.js"></script>
<script type="text/javascript" src="calculateStub.js"></script>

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
<odin:form action="/com/insigma/siis/local/module/oldagemgmt/benefitbackpay/SaveAction.do?method=save" method="post">

<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar isLast="true" text="保存(<U>S</U>)"  handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>

<odin:groupBox title="收回信息" >
			
	 <odin:tabLayOut/>
	 	<tr>
	 		 <td>
	 		 	<table cellpadding="0" cellspacing="0" width="">
		   			 <odin:tabLayOut/>
		   			 		<tr>
					   			<tags:BasicCorpInfoSimple  dispWidth="230"/>
			   				</tr>
		   			 		<tr>
								<odin:select property="eic023" label="收回类型" required="true"  codeType="eic023" filter="aaa105 is null"></odin:select>
								<odin:dateEdit property="aae042" label="收回年月" format="Ym"  required="true"/>
								<odin:textEdit property="eac046" label="收回金额"  required="true"/>
								<odin:hidden property='param1'/>
		   					</tr>
		   					<tr>
								<odin:textEdit property="aae013" label="备注" size="120" colspan="6" />
		   					</tr>
		   					<tr>
		   						<odin:dateEdit property="aae041_a" label="开始年月"value="" format="Ym"/>
		   						<odin:dateEdit property="aae042_a" label="终止年月"value="" format="Ym" onchange="changeAae042()"/>
		   					</tr>
		   		</table>
		   	 </td>
		 </tr>
</odin:groupBox>

 
  <tr>
	<td>
			<table id="hide" style="display: none;" width="100%"  cellpadding="0" cellspacing="0" >
	 		<odin:tabLayOut/>
	 			<tr>
	 		 		<td>
	 		 			<table cellpadding="0" cellspacing="0" width="100%">
		   			 	<odin:tabLayOut/>
		   			 		<tr>
		   						<odin:select property="aae145" label="支付方式" codeType="aae145" required="true"/>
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
		   				</table>
		   			</td>
		   		</tr>
		   		
		   		
		   	</table>
	</td>
</tr>
<odin:toolBar property="myToolBar" >
	<odin:fill></odin:fill>
  	<odin:separator />
	<odin:buttonForToolBar text="&nbsp增&nbsp加&nbsp&nbsp&nbsp" handler="addProject"/>
	<odin:separator />
	<odin:buttonForToolBar  text="&nbsp减&nbsp少&nbsp&nbsp&nbsp" handler="reduceProject"/>
	<odin:separator />
	<odin:buttonForToolBar isLast="true"  text="&nbsp&nbsp&nbsp计&nbsp算&nbsp" handler="calculate1"/>
</odin:toolBar>
<table ><tr><td valign="top"><div id="div_grid"></div></td></tr></table>
<odin:editgrid sm="row" property="gridItem" topBarId="myToolBar" applyTo="div_grid" autoFill="false" title="调资项目"   counting="true" grouping="true" groupCol="hz"  width="765" height="300">
<odin:gridDataModel>
  <odin:gridDataCol name="flag" />
  <odin:gridDataCol name="hz" />
  <odin:gridDataCol name="aaa036" />
  <odin:gridDataCol name="aaa037" /> 
  <odin:gridDataCol name="eae019" type="number"/>
  <odin:gridDataCol name="aae041" type="number"/>
  <odin:gridDataCol name="aae042" type="number" />
  <odin:gridDataCol name="eae046s" type="number" isLast="true"/>
 
</odin:gridDataModel>
<odin:gridColumnModel>
  <odin:gridColumn  header="selectall" gridName="gridItem"  dataIndex="flag" width="30" edited="true" editor="checkbox"  />
  <odin:gridColumn  header="汇总"  dataIndex="hz" width="50" hidden="true"/>
  <odin:gridColumn  header="项目代码"  dataIndex="aaa036" width="70"/>
  <odin:gridColumn  header="项目名称" dataIndex="aaa037" width="90"/>
  <odin:gridColumn  header="待遇金额" dataIndex="aae019" editor="number" width="100"   countType="sum" width="100" editor="number" edited="true"/> 
  <odin:gridColumn  header="开始年月" dataIndex="aae041"  editor="number" edited="true"   width="70" format="Ym"/>
  <odin:gridColumn  header="终止年月" dataIndex="aae042"  editor="number" edited="true"   width="70" format="Ym"/>
  <odin:gridColumn  header="单项合计金额" dataIndex="eae046s" editor="number" decimalPrecision="2"   width="100" isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>		
</odin:editgrid>
<odin:hidden property="eae003"/>
<odin:hidden property="aac001"/><!-- 人员ID -->
<odin:hidden property="aac003"/><!-- 人员姓名 -->
<odin:hidden property="aaz159"/><!-- 人员参保关系ID -->
<odin:hidden property="aae135"/><!-- 人员证件编码 -->
</odin:form>
</odin:base>
</body>
</html>
<tags:SysParam />
<tags:SysCalControl/>

