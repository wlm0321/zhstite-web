<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<script type="text/javascript" src="retrieveItemInfoStub.js"></script>
<script type="text/javascript" src="retrievePayInfoStub.js"></script>
<script type="text/javascript" src="retrieveProjectItemsStub.js"></script>
<script type="text/javascript" src="BenefitAdjust.js"></script>
<script type="text/javascript" src="Project.js"></script>
<script type="text/javascript" src="getBankAccountInfoStub.js"></script>
<script type="text/javascript" src="basicVerifyStub.js"></script>



<%
	response.setHeader("Pragma","No-cache") ;
	response.setHeader("Cache-Control","no-cache");
	response.setDateHeader("Expires", 0);
%>
<script type="text/javascript">
	function renderDate(dateVal){
	   if(!(dateVal==null||dateVal=="")){
	   		if(parseInt(dateVal)>0){
	   			return dateVal; 
	   		} 
       		return Ext.util.Format.date(dateVal,'Ym');
		}
	}
</script>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>待遇调整（补发）</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
</head>  
<body> 
<odin:base>
<br><table><tr><td height="8"></td></tr></table>
<tags:BasicEmpInfo  onPersonSelected="retriveInfo" />
<odin:form action="/com/insigma/siis/local/module/oldagemgmt/benefitadjust/SaveAction.do?method=save" method="post">

<tags:ShortcutKey/>
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text=""/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar text="计算(<U>C</U>)" handler="compute" iconCls="iconToolBarBtnCompute"/>
	<odin:buttonForToolBar isLast="true"  text="保存(<U>S</U>)" handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>
<tags:SysParam/>
<table width="100%">   
<tr>
	<td>
		<odin:groupBox title="调资信息" >
			<table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0"> 
				<tr>
					   <tags:BasicCorpInfoSimple  dispWidth="300" />
					  
			   </tr>
			   <tr>
			   	 <odin:select property="eae003" codeType="eae003" label="待遇类别" required="true" onchange="eae003Change"/> 
			   	 <odin:select property="eae060" label="调整原因" required="true" codeType="eae060" value="1"/>				               
			     <td align="right"><odin:checkbox property="eae013" label="是否调整工资档案" /></td>
			   </tr>
			   	<tr>
			   		<odin:hidden property="aac001"/>		   					   		
				   	<odin:textEdit property="aae013" label="备注" colspan="4" size="89"/>
				   	<odin:hidden property="flag"/>
			   	</tr>
			   	<tr>
				   	 <odin:select property="aac013" label="户口性质"   codeType="AAC013"  />
				   	 <odin:select property="aae116" label="发放状态"   codeType="AAE116"  />
			   	</tr>			                    
			</table>
			
	
		</odin:groupBox>  
		
		
		<div id="div_grid1">
		<odin:groupBox title="支付信息" property="mygroupBox1" >
			<table border="0" id="myform6" align="center" width="100%"  cellpadding="0" cellspacing="0"> 
				<odin:tabLayOut/>
				 <tr>
			   	 <td colspan="6">
			   	 	<table>			   	 	
			   	 	<odin:tabLayOut></odin:tabLayOut>
			   	 	  <tr>
					  <odin:select property="aae145"  codeType="aae145" label="&nbsp&nbsp&nbsp支付方式"  onchange="divChange" filter="aaa102 in ('11','12','21')"/>
					  <td></td><td></td> 
					  <td></td><td></td>
					  </tr>			   	 	
					  </table>				
			   	 	<table id="div_table" style="display:none">			   	 	
			   	 	<odin:tabLayOut></odin:tabLayOut>
					<tr>
				 		<odin:select property="aae008" codeType="aae008" label="&nbsp&nbsp&nbsp&nbsp发放银行" size="24"/>
			   	 		<odin:textEdit property="aae010" label="银行账号"/>
			   	 		<td ></td><td ></td>
					</tr>
			   	 	 </table>
			   	 	 <table id="div_table2" style="display:none">
			   	 	 <odin:tabLayOut></odin:tabLayOut>
			   	 	 <tr >
				 		<odin:textEdit property="eaz049" label="开户银行名称"/>
			   	 		<odin:textEdit property="aae009" label="开户名"/>
			   	 		<td ></td><td ></td> 
					</tr>
			   	 	 </table>
					 <table id="div_table1" style="display:none">
					 <odin:tabLayOut></odin:tabLayOut>
					<tr >	
			   		<odin:textEdit property="eac014" label="&nbsp&nbsp收款人姓名" />	
			   		<odin:textEdit property="eac016" label="邮政编码" />	   		
				   	<odin:textEdit property="eac015" label="联系地址" />
			   		</tr>
					 </table>
					 <table id="div_table3" style="display:none">
					 <odin:tabLayOut></odin:tabLayOut>
					<tr >
			   	 	<odin:select property="eae021" label="与参保人关系" codeType="eae021" size="24"/>
			   	 	<odin:textEdit property="aae133" label="领取人姓名"/>
			   	 	<odin:textEdit property="aae136" label="领取人证件号码" /> 
			   	 	</tr>
					 </table>
			   	 </td>
			   	</tr>
			 </table>
		</odin:groupBox>  
		</div>
		
		<odin:groupBoxNew contentEl="div_grid1" property="mygroupBox2" collapsible="true"></odin:groupBoxNew>
		
		            		
	<table>
		<tr>
			<odin:dateEdit property="beginym" label="起止年月" format="Ym" onchange="beginYM()" />
			<td>-</td>	
			<odin:dateEdit property="endym" format="Ym" onchange="endYM()"/>
		</tr>
	</table>
	</td>
</tr>
</table>

 	<odin:hidden property="eae007"/>


<odin:toolBar property="myToolBar" >
	<odin:fill></odin:fill>
  	<odin:separator />
	<odin:buttonForToolBar text="&nbsp增&nbsp加&nbsp&nbsp&nbsp" handler="addProject"/>
	<odin:separator />
	<odin:buttonForToolBar isLast="true"  text="&nbsp&nbsp&nbsp减&nbsp少&nbsp" handler="reduceProject"/>
</odin:toolBar>
<table ><tr><td valign="top"><div id="div_grid"></div></td></tr></table>
<odin:editgrid sm="row" property="gridItem" topBarId="myToolBar" applyTo="div_grid" autoFill="false" title="调资项目"   counting="true" grouping="true" groupCol="hz"  width="765" height="300" afteredit="doEdit">
<odin:gridDataModel>
  <odin:gridDataCol name="flag" />
  <odin:gridDataCol name="hz" />
  <odin:gridDataCol name="aaa036" />
  <odin:gridDataCol name="aaa037" /> 
  <odin:gridDataCol name="eae019" type="number"/>
  <odin:gridDataCol name="tzje" type="number"/>
  <odin:gridDataCol name="aae019" type="number"/>
  <odin:gridDataCol name="aae041" type="number"/>
  <odin:gridDataCol name="aae042" type="number"/>
  <odin:gridDataCol name="eac062" type="number"/>
  <odin:gridDataCol name="eac063" type="number" isLast="true"/>
</odin:gridDataModel>
<odin:gridColumnModel>
  <odin:gridColumn  header="selectall" gridName="gridItem"  dataIndex="flag" width="30" edited="true" editor="checkbox"  />
  <odin:gridColumn  header="汇总"  dataIndex="hz" width="50" hidden="true"/>
  <odin:gridColumn  header="项目代码"  dataIndex="aaa036" width="70"/>
  <odin:gridColumn  header="项目名称" dataIndex="aaa037" width="90"/>
  <odin:gridColumn  header="原待遇金额"  renderer="defaultSumRender" countType="sum" width="100" editor="number"  dataIndex="eae019" editor="number" width="80" edited="false"/>
  <odin:gridColumn  header="调整金额" dataIndex="tzje" renderer="defaultSumRender" countType="sum" width="100" editor="number"  editor="number" width="80"/> 
  <odin:gridColumn  header="调整后待遇金额" dataIndex="aae019" editor="number" width="100"  renderer="defaultSumRender" countType="sum" width="100" editor="number" edited="false"/> 
  <odin:gridColumn  header="开始年月" dataIndex="aae041"  editor="date" edited="true"  renderer="renderDate" width="70" format="Ym"/>
  <odin:gridColumn  header="终止年月" dataIndex="aae042"  editor="date" edited="true"  renderer="renderDate" width="70" format="Ym"/>
  <odin:gridColumn  header="补发月数" dataIndex="eac062"  width="60"/> 
  <odin:gridColumn  header="补发金额" dataIndex="eac063"  renderer="defaultSumRender" countType="sum" width="100" editor="number" edited="false"  width="90" isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>		
</odin:editgrid>
<div style="font:12px;color:red">&nbsp&nbsp&nbsp&nbsp如果选择了调整工资档案则终止年月为空</div>
<br> 
</odin:form>

<script>
	Ext.onReady(function(){
		if(MDParam.param1 == "RTTRMT_CALC_CORP"){
			odin.loadDataForSelectStore('eae003','EAE003',null,"aaa105='10'");
		}
		if(MDParam.param1 == "RTTRMT_CALC_GOV"){
			odin.loadDataForSelectStore('eae003','EAE003',null,"aaa105='11'");
		}
		if(MDParam.param1 == "RTTRMT_CALC_JB"){
			odin.loadDataForSelectStore('eae003','EAE003',null,"aaa105='12'");
		}
		if(MDParam.param1 == "RTTRMT_CALC_NB"){
			odin.loadDataForSelectStore('eae003','EAE003',null,"aaa105='14'");
		}
		if(MDParam.param1 == "RTTRMT_CALC_JZ"){
			odin.loadDataForSelectStore('eae003','EAE003',null,"aaa105 ='90'");
		}
		Ext.getCmp('mygroupBox2').hide();
	});
</script>

</odin:base>
</body>
</html>
<tags:SysCalControl/>

