<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>其他一次性支付</title>
<odin:head/>

<script type="text/javascript" src="payback1.js"></script>
<script type="text/javascript" src="loadBasicMessageStub.js"></script>

<odin:MDParam></odin:MDParam>
</head>

<body>
<odin:base>
<odin:form action="/com/insigma/siis/local/module/suburbiamgmt/payback1/SaveAction.do?method=save" method="post">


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
	<odin:buttonForToolBar  text="计算(<U>C</U>)"  handler="compute" iconCls="iconToolBarBtnCompute"/>
	<odin:buttonForToolBar isLast="true" text="保存(<U>S</U>)"  handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>

<odin:groupBox title="收支信息" >
			
	 <odin:tabLayOut/>
	 	<tr>
	 		 <td>
	 		 	<table cellpadding="0" cellspacing="0" width="">
		   			 <odin:tabLayOut/>	 	
		   			 		<tr>
								<odin:select property="eic023" label="收回类型" required="true"  codeType="eic023"  value='16' filter=" aaa102 in (16)"></odin:select>
								<odin:dateEdit property="aae042" label="收回年月" format="Ym"  required="true"/>
								<odin:textEdit property="eac046" label="收回金额"  required="true"   readonly="true"/>
		   					</tr>
		   					<tr>
		   						<odin:select property="aac013" label="户口性质"  readonly="true" codeType="AAC013"  />
								<odin:select property="enc010" label="有无缴费"  readonly="true" codeType="ENC010"  />
								<odin:textEdit property="aae013" label="备注" />
		   					</tr>
		   		</table>
		   	 </td>
		 </tr>
</odin:groupBox>
<odin:groupBox title="项目信息" >
<tr>
	<td>		   
		  
  <odin:toolBar property="btnToolBar">
			<odin:textForToolBar text="项目组成" />
			<odin:fill></odin:fill>
			<odin:buttonForToolBar text="增加项目" handler="doAdd" />
			<odin:buttonForToolBar text="删除项目" handler="doCancel" isLast="true" />
</odin:toolBar>
  
 <odin:editgrid property="griddata"  counting="true" grouping="true" groupCol="hz"  width="770" height="240" beforeedit="doChange1" afteredit="doChange2"  topBarId="btnToolBar" sm="checkbox"   autoFill="true">
<odin:gridDataModel>
  <odin:gridDataCol name="hz" />
  <odin:gridDataCol name="aaa036"/>
  <odin:gridDataCol name="aaa037" />
  <odin:gridDataCol name="aae019" isLast="true"/>
  
</odin:gridDataModel>
<odin:gridColumnModel>
 <odin:gridRowNumColumn/>
   <odin:gridColumn  header="汇总"  dataIndex="hz" width="50" hidden="true"/>
<odin:gridColumn  header="项目编码" width="150" editor="text" dataIndex="aaa036" edited="false"/>
<odin:gridColumn  header="养老金项目" width="150" editor="text" edited="false" dataIndex="aaa037" />
<odin:gridColumn  header="项目金额" dataIndex="aae019"   editor="number"  width="100" edited="true" renderer="defaultSumRender" countType="sum" decimalPrecision="2"  isLast="true"/>  
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>
</odin:editgrid>

 
 
 
 
 
   </td>
</tr>



  <tr>
	<td>
<table width="98%" align="center">
			<tr>
				<td>
					<odin:gridSelectColJs name="aae145" codeType="AAE145" ></odin:gridSelectColJs> 
					<odin:gridSelectColJs name="aae008" codeType="AAE008" ></odin:gridSelectColJs> 
					<odin:gridWithPagingTool property="grid3" title="支付信息" sm="row" rowDbClick="doDbClick" isFirstLoadData="false" autoFill="false" forceNoScroll="false" 
						width="778" height="410" url="/common/pageQueryAction.do?method=query" >
						<odin:gridJsonDataModel root="data" totalProperty="totalCount">
  							<odin:gridDataCol name="eaz047" />
  							<odin:gridDataCol name="aae002" />
  							<odin:gridDataCol name="eac064" />
  							<odin:gridDataCol name="eac046" />
 							<odin:gridDataCol name="aae145" />
  							<odin:gridDataCol name="aae008" />
  							<odin:gridDataCol name="aae010" isLast="true"/>
						</odin:gridJsonDataModel>
						<odin:gridColumnModel>
						  	<odin:gridColumn  header="" dataIndex="eaz047" hidden="true"/>
						  	<odin:gridColumn  header="业务期" dataIndex="aae002" width="80"/>
						  	<odin:gridColumn  header="应支付年月" dataIndex="eac064" width="80" hidden="true"/>
						  	<odin:gridColumn  header="支付总额" dataIndex="eac046" width="100"/>
						  	<odin:gridColumn  header="支付方式" dataIndex="aae145" codeType="AAE145" editor="select" edited="false" width="100"/>
						  	<odin:gridColumn  header="发放银行" dataIndex="aae008" codeType="AAE008" editor="select" edited="false" width="100"/>
						  	<odin:gridColumn  header="银行帐号" dataIndex="aae010" width="150" isLast="true"/>
						</odin:gridColumnModel>
						<odin:gridJsonData>
							{
								'totalCount':0,
			 					'data':[]	
							}
						</odin:gridJsonData>
					</odin:gridWithPagingTool>
				</td>
			</tr>
		</table>		   
	</td>
</tr>

  







</odin:groupBox>
  <tr>
	<td>		   
		<odin:groupBox title="收回信息" >
			<table width="100%"  cellpadding="0" cellspacing="0" >
	 		<odin:tabLayOut/>
	 			<tr>
	 		 		<td>
	 		 			<table cellpadding="0" cellspacing="0" width="100%">
		   			 	<odin:tabLayOut/>
		   			 		<tr>
		   						<odin:select property="aae145" label="收回方式" codeType="aae145" required="true" onchange="aae145Change"/>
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
		   						<odin:textEdit property="eac014"label="姓名"></odin:textEdit>
		   						<odin:textEdit property="eac015" label="地址" />
		   						<odin:numberEdit property="eac016" label="邮编" maxlength="6"></odin:numberEdit>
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
		   						<odin:textEdit property="aae133" label="姓名" />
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
  
<odin:hidden property="aac001"/><!-- 人员ID -->
<odin:hidden property="aac003"/><!-- 人员姓名 -->
<odin:hidden property="aaz159"/><!-- 人员参保关系ID -->
<odin:hidden property="aae135"/><!-- 人员证件编码 -->
<odin:hidden property="aaz001"/><!-- 人员证件编码 -->
<script>
	Ext.onReady(function(){
		document.all.aae042.value=SysParam.pyym; //默认
	});	
</script>
</odin:form>
</odin:base>
</body>
</html>
<tags:SysParam />
<tags:SysCalControl/>

