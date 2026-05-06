<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>工伤定期转一次性支付</title>
<odin:head/>

<script type="text/javascript" src="FixToOncePay.js"></script>
<script type="text/javascript" src="loadBasicMessageStub.js"></script>
<script type="text/javascript" src="getBankAccountInfoStub.js"></script>
<script type="text/javascript" src="selectLocalavgStub.js"></script>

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
<odin:form action="/com/insigma/siis/local/module/injurymgmt/fixtooncepay/SaveAction.do?method=save" method="post">
<odin:hidden property="aac001"/>
<odin:hidden property="aaz001"/><!-- 单位ID -->
<odin:hidden property="eab001"/><!-- 单位编码 -->
<odin:hidden property="aae044"/><!-- 单位名称 -->
<odin:hidden property="aaz159"/><!-- 人员参保关系ID -->
<odin:hidden property="aae135"/><!-- 人员证件编码 -->
<odin:hidden property="aac003"/><!-- 人员姓名 -->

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
		   <tr>					
		  		<odin:numberEdit property="elc014" label="一次性待遇总和" required="true" readonly="true"   />	
		  		<odin:numberEdit property="elc015" label="已领取总额" onchange="elc015Change()" required="true" />
		  		<odin:numberEdit property="elc016" label="本次实发金额" readonly="true" required="true" />	
		   </tr>
		   <tr>							
		    	<odin:textEdit property="aae013" label="备注" colspan="4" size="74"/>
		    	<odin:numberEdit property="elc001s" label="市平工资" readonly="true" />
		    	<td></td><td></td>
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
  
</table>

<table width="98%" align="center" >      
	<odin:editgrid property="list" title="待遇发放项目明细" height="150" >
		<odin:gridDataModel>
			<odin:gridDataCol name="eac064" />
  			<odin:gridDataCol name="aaa036" />
  			<odin:gridDataCol name="aaa037" />
  			<odin:gridDataCol name="aae019" isLast="true"/>
		</odin:gridDataModel>
		<odin:gridColumnModel>
			<odin:gridColumn  header="应支付年月" dataIndex="eac064" width="60" />
  			<odin:gridColumn id="yes" header="待遇项目代码" width="70" dataIndex="aaa036" />
  			<odin:gridColumn  header="待遇项目名称" dataIndex="aaa037"width="70" />  
  			<odin:gridColumn  header="待遇金额" dataIndex="aae019" width="70" isLast="true"/>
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

