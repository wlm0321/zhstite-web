<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>事业养老核定</title>
<odin:head/>
<script type="text/javascript" src="checkTreatStub.js"></script>
<script type="text/javascript" src="EnterpriseReg.js"></script>
<script type="text/javascript" src="checkPersonInfoStub.js"></script>
<script type="text/javascript" src="checkOldStub.js"></script>
<script type="text/javascript" src="checkMonthStub.js"></script>
<script type="text/javascript" src="calStub.js"></script>
<script type="text/javascript" src="searchaae010Stub.js"></script>
<script type="text/javascript" src="getBankAccStub.js"></script>
<script type="text/javascript" src="checkSameStub.js"></script>
<script type="text/javascript" src="query0Stub.js"></script>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>


<br><table><tr><td height="8"></td></tr></table>
<tags:BasicEmpInfo  onPersonSelected="checkEnterbenefitConfirm" />
<odin:form action="/com/insigma/siis/local/module/oldagemgmt/enterprisereg/SaveAction.do?method=save" method="post">

<tags:ShortcutKey/>
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text=""/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar  text="计算(<U>C</U>)"  handler="compute" iconCls="iconToolBarBtnCompute"/>
	<odin:buttonForToolBar isLast="true"  text="保存(<U>S</U>)" handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>
<tags:SysParam/>
   		<odin:groupBox title="基本信息">
   				<table width="100%"  cellpadding="0" cellspacing="0" >
 				<odin:tabLayOut/> 
			   	<tr>
			   	 	<tags:BasicCorpInfoSimple required="true" dispWidth="205" />
			   	 	<td  colspan="2"><table><tr>
			   	 	<odin:select property="eac152"  codeType="eac152" label="&nbsp&nbsp&nbsp人员类别" size="18"  required="true"  onchange="checkperson"/>
			   	 	</tr></table></td>
			   	</tr>
   				<tr> 
	   				<odin:select property="aic161"  codeType="aic161" label="离退休类别"   filter=" aaa102 in (10,20,21,30,22,23,28,29,90,26)" required="true"  size="18"></odin:select>
     				<odin:dateEdit property="aic162" label="退休时间"  required="true" onchange="aic162Date(this)"  size="18"/> 
     				<odin:dateEdit property="eae007" label="待遇开始年月" format="Ym"  required="true" onchange="eae007Change()" size="18"/>   
   				</tr> 
   				<tr>
   				    <odin:select property="eic090" label="行政职务(级别)" codeType="EIC090" size="18"/>  
	     			<odin:select property="eic091" label="技术职称" codeType="EIC091" size="18"/>	     			
	     			<odin:select property="eic092" label="技术等级" codeType="EIC092"  size="18"/> 
	  			</tr>
	  			<tr>
	  				<odin:select property="eic073" label="机关工勤人员" codeType="EIC073" size="18" value="0" />
	  				<odin:select property="eic037" label="事改企人员" codeType="EIC037" size="18" value="0" />
	  			</tr>
		   		 <tr>   		   		     			  				 
	   				<odin:hidden property="aae201"/>
	   				<td colspan="2" ><table   id="aaaa" ><tr>
	   				<odin:textEdit property="aae201y" label="实际缴费年限"  width="50" required="true" readonly="true"/>
	   				<odin:textEdit property="aae201m" label="&nbsp年"  width="55" readonly="true"/><td style="font:12px">月</td>
	   				</tr></table></td>
	   				<td colspan="2"  ><table id="bbbb" ><tr>
	   				<odin:hidden property="aae200" />
	   				<odin:textEdit property="aae200y" label="视同缴费年限" width="50" required="true" readonly="true"/>
	   				<odin:textEdit property="aae200m" label="&nbsp年" width="38" readonly="true"/><td style="font:12px">月</td>
	   				</tr></table></td> 
	   				 <td colspan="2"    ><table  id="cccc"   ><tr>
	   				<odin:hidden property="eic022"/>	
	   				<odin:textEdit property="eic022y" label="累计缴费年限" width="50" readonly="true" required="true"/>
	   				<odin:textEdit property="eic022m" label="&nbsp年" width="50" readonly="true"/><td style="font:12px">月</td>
	   				</tr></table></td>	    				 			
   				</tr> 

 				
		   		<tr >
		   			 <td colspan="2" ><table><tr>
	   				<odin:hidden property="eic027"/>	
	   				<odin:textEdit property="eic027y" label="&nbsp&nbsp&nbsp&nbsp连续工龄" width="50"   required="true" />
	   				<odin:textEdit property="eic027m" label="&nbsp年" width="55"   /><td style="font:12px">月</td>
	   				</tr></table></td> 	
   					<odin:select property="aac019" label="特殊工种" size="18"  codeType="aac019" value="0"/>
   					<td colspan="2"><table><tr>
	   				<odin:hidden property="aae204"/> 
	   				<odin:textEdit property="aae204y" label="特殊工种折算 "  width="50"  value="0"/> 
	   				<odin:textEdit property="aae204m" label="&nbsp年" width="50"  value="0" /><td style="font:12px">月</td> 
	   				</tr></table></td>  	

   				</tr>
		   		<tr> 			   		
			   		<odin:select property="aaa154" label="荣誉级别" codeType="aaa154"  value= "000" size="18"/>
			   		<odin:dateEdit property="aac054" label="荣誉时间"  onchange="aac054Date(this)" size="18"/>	
			   		 <odin:textEdit property="eic009" label="核定养老金" readonly="true" size="21"/>   	   	   							   	   	        
			   	</tr>
			   	<tr>
			  	 	<odin:textEdit property="aic165" label="个人帐户储存额" readonly="true" size="21"/>
			  	     <odin:textEdit property="eac062" label="补发月数"   readonly="true" size="21"  />
			  		 <odin:textEdit property="eac063" label="补发金额" readonly="true" size="21"/>		  	
			   	</tr>
		   		<tr>
		   			<odin:numberEdit property="aaaa11" label="转入养老金" size="21"  readonly="true" value="0"  />
		   			<odin:textEdit property="aae013" label="备注" colspan="4" size="73"/>
		   		</tr>
		</table>
		</odin:groupBox>

 
  <tr>
	<td>		   
		<odin:groupBox title="支付信息" >
			<table width="100%"  cellpadding="0" cellspacing="0" >
	 		<odin:tabLayOut/>
	 			<tr>
	 		 		<td>
	 		 			<table >
		   			 	<odin:tabLayOut/>
		   			 		<tr>
		   						<odin:select property="aae145" label="支付方式" codeType="aae145"  filter=" aaa102 in (11)" value="11"  required="true"/>
		   						<odin:select property="YHLX" codeType="YHLX" label="&nbsp&nbsp&nbsp发放银行选择" value="1003" data="['1001','社会保障卡银行帐户'],['1002','市民卡绑定银行帐户'],['1003','自定义帐户']" onchange="getYHLX()" />
		   						<odin:select property="aae008" label="发放银行"codeType="aae008" size="24"   filter=" aaa102 in (1000,2020,3000,4000,5000,7000)" />
		   					</tr>
		   					 <tr>			   	 
								    <odin:textEdit property="aae010" label="银行帐号" />	
			   					     <odin:textEdit property="aae007" label="邮政编码" />
			                    	 <odin:textEdit property="aae005" label="联系电话" />			   	 		   	 		
			                </tr>
	   			 	<odin:tabLayOut/>
		   			 		<tr>
		   					<odin:textEdit property="eaz049" label="异地发放银行" colspan="6" size="130"/>   	 		   	 		
		   							   				
		   					</tr>
	
			                 <tr>			   	 
			   						 <odin:textEdit property="aae006" label="家庭地址"  colspan="6"   size="130"/>			   	 		   	 		
			                </tr>	
		   				</table>
		   			</td>
		   		</tr>		   		
		   	</table>
		</odin:groupBox>
	</td>
</tr>
  
  
  <odin:toolBar property="btnToolBar">
			<odin:textForToolBar text="项目组成" />
			<odin:fill></odin:fill>
			<odin:buttonForToolBar text="增加项目" handler="doAdd" />
			<odin:buttonForToolBar text="删除项目" handler="doCancel" isLast="true" />
</odin:toolBar>
  
 <odin:editgrid property="griddata"  counting="true" grouping="true" groupCol="hz"  width="770" height="340" beforeedit="doChange1" afteredit="doChange2"  topBarId="btnToolBar" sm="checkbox"   autoFill="true">
<odin:gridDataModel>
  <odin:gridDataCol name="hz" />
  <odin:gridDataCol name="aaa036"/>
  <odin:gridDataCol name="aaa037" />
  <odin:gridDataCol name="aae019"/>
   <odin:gridDataCol name="eac062"/>
  <odin:gridDataCol name="eac063" isLast="true"/>
</odin:gridDataModel>
<odin:gridColumnModel>
 <odin:gridRowNumColumn/>
   <odin:gridColumn  header="汇总"  dataIndex="hz" width="50" hidden="true"/>
<odin:gridColumn  header="项目编码" width="150" editor="text" dataIndex="aaa036" edited="false"/>
<odin:gridColumn  header="养老金项目" width="150" editor="text" edited="false" dataIndex="aaa037" />
<odin:gridColumn  header="项目金额" dataIndex="aae019"   editor="number"  width="100" edited="true" renderer="defaultSumRender" countType="sum" decimalPrecision="2"/>  
<odin:gridColumn  header="补发月数" dataIndex="eac062" width="100" edited="false"/>
<odin:gridColumn  header="补发金额" dataIndex="eac063" decimalPrecision="2" renderer="defaultSumRender" countType="sum" width="100" editor="number"   isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>
</odin:editgrid>
<odin:hidden property="aac003"/><!-- 人员姓名 -->
<odin:hidden property="eab001"/><!-- 单位编码 -->
<odin:hidden property="aae044"/><!-- 单位名称 -->
<odin:hidden property="aaz159"/><!-- 人员参保关系ID -->
<odin:hidden property="aae135"/><!-- 人员证件编码 -->
<odin:hidden property="aac001"/><!-- 人员ID -->
<odin:hidden property="aac007"/><!--参加工作时间 -->

<script>
	Ext.onReady(function(){
	
		document.all.aic162.value=SysParam.sysdate.format('Y-m-d'); //默认设置页面	
		document.all.eae007.value=Date.addMonthYM(SysParam.sysdate.format('Ym'),1);



	
	});	
</script>



</odin:form>
</odin:base>
</body>
<tags:SysParam/>
<tags:SysCalControl/>

