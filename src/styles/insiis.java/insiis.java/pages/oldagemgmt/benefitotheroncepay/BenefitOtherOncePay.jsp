<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>养老其他一次性支付</title>
<odin:head/>

<script type="text/javascript" src="BenefitOtherOncePay.js"></script>
<script type="text/javascript" src="loadBasicMessageStub.js"></script>
<script type="text/javascript" src="getReciAccStub.js"></script>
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
<odin:form action="/com/insigma/siis/local/module/oldagemgmt/benefitotheroncepay/SaveAction.do?method=save" method="post">
<odin:hidden property="gridresultvalue"/>
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar  text="计算(<U>C</U>)"  handler="compute" iconCls="iconToolBarBtnCompute"/>
	<odin:buttonForToolBar isLast="true" text="保存(<U>S</U>)"  handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>



<odin:groupBox title="支付信息" >
			
	 <odin:tabLayOut/>
	 	<tr>
	 		 <td>
	 		 	<table cellpadding="0" cellspacing="0" width="">
		   			 <odin:tabLayOut/>
		   			 		<tr>
					   			<tags:BasicCorpInfoSimple  dispWidth="230"/>
			   				</tr>
		   			 		<tr>
								<odin:select property="eic023" label="支付类型" required="true"  codeType="eic023" onchange="eic023Change"></odin:select>
								<odin:dateEdit property="aae042" label="支付年月" format="Ym"  required="true"/>
								<odin:textEdit property="eac046" label="支付金额"  required="true"/>
		   					</tr>
		   					<tr>
								<odin:textEdit property="aae013" label="备注" size="120" colspan="6" />
		   					</tr>

		   		
		   		</table>
		   				 	
		   		 <table id="aaaaaaaa"   style="display: none;" cellpadding="0" cellspacing="0" width="100%">
		   			 	<tr>	   						
		   					<odin:select property="gyxx" label="供养类型" />   					
		   				</tr>	
		   		 </table>
		   	 	</td>
		 </tr>
</odin:groupBox>

 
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
		   						<odin:textEdit property="aae136" label="证件号码" onchange="aae136change()" />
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
		</odin:groupBox>
	</td>
</tr>
<tr>
   <td>
	<div id="grid2"></div>
   </td>
</tr>
<odin:editgrid property="gridresult" applyTo="grid2" title="结果列表" width="680" height="250" forceNoScroll="true" >
<odin:gridJsonDataModel root="data" totalProperty="totalCount" > 
<odin:gridDataCol name="aaa036"/>
  <odin:gridDataCol name="aaa037"/>
  <odin:gridDataCol name="eia008" isLast="true"/>
</odin:gridJsonDataModel>
<odin:gridColumnModel>
<odin:gridRowNumColumn />
  <odin:gridColumn  header="待遇项目代码" width="100" dataIndex="aaa036" edited="false"/>
  <odin:gridColumn  header="待遇项目名称" dataIndex="aaa037" width="260" edited="false"/>  
  <odin:gridColumn  header="金额" dataIndex="eia008" width="90" editor="number" edited="true" isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	{
	    'totalCount':0,
        'data':[]
    }
</odin:gridJsonData>		
</odin:editgrid>
<odin:hidden property="eae003"/>
<odin:hidden property="aac001"/><!-- 人员ID -->
<odin:hidden property="aac003"/><!-- 人员姓名 -->
<odin:hidden property="aaz159"/><!-- 人员参保关系ID -->
<odin:hidden property="aae135"/><!-- 人员证件编码 -->
<script>
	Ext.onReady(function(){
		document.all.aae042.value=SysParam.pjym; //默认
		if(MDParam.param1 == "RTTRMT_CALC_CORP"){
			odin.loadDataForSelectStore('eic023','EIC023',null,"aaa105='10'");
		}
		
		if(MDParam.param1 == "RTTRMT_CALC_SHJZ"){
			odin.loadDataForSelectStore('eic023','EIC023',null,"aaa105='90'");
			
			document.getElementById("aaaaaaaa").style.display=""; 
			
			
			
		}
  		
  			
	});	
</script>
</odin:form>
</odin:base>
</body>
</html>
<tags:SysParam />
<tags:SysCalControl/>

