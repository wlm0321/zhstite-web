<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>城乡居民养老退休待遇核定</title>
<odin:head/>
<script type="text/javascript" src="nbhjbjifa.js"></script>
<script type="text/javascript" src="basicVerifyStub.js"></script>
<script type="text/javascript" src="calCommonStub.js"></script>
<script type="text/javascript" src="calSoldierStub.js"></script>
<script type="text/javascript" src="getOldAgeAccountInfoStub.js"></script>
<script type="text/javascript" src="takeBindingBankCardStub.js"></script>
<script type="text/javascript" src="lastAcountStub.js"></script>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>

<odin:keyMap property="testAddKey">
    <odin:keyMapItem key="W" alt="true"  fn="odin.openOpLogList"></odin:keyMapItem>
	<odin:keyMapItem key="C" alt="true"  fn="doCount"></odin:keyMapItem>
	<odin:keyMapItem key="S" alt="true"  fn="save" isLast="true"></odin:keyMapItem>
</odin:keyMap>

<odin:form action="/com/insigma/siis/local/module/suburbiamgmt/newbenefitconfirm/SaveAction.do?method=save" method="post">

<table>
	<tr>
		<td height="26" >&nbsp;</td>
	</tr>
</table>

<tags:BasicEmpInfo  onPersonSelected="doSelect" onPersonCleared="doReset"/>

<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar  text="计算(<U>C</U>)"  handler="doCount" iconCls="iconToolBarBtnCompute"/>
	<odin:buttonForToolBar isLast="true" text="保存(<U>S</U>)"  handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>




<table width="98%" align="center" >      
<tr>
	<td>
	   <odin:groupBox title="基本信息" >
		   	<table width="100%"  cellpadding="0" cellspacing="0" >
		   	<odin:tabLayOut/>
		   	   <tr>
			   	 <tags:BasicCorpInfoSimple  dispWidth="246" required="true" selectSuccess="doChange"/>
			   </tr>
				<tr> 
					<odin:select property="enc001"  codeType="enc001" label="退休类别"  required="true" onchange="enc001Change"></odin:select>
					<odin:textEdit property="aae079" label="最后一次到账时间" readonly="true"></odin:textEdit>
					<odin:dateEdit property="aic162" label="退休时间" required="true" format="Y-m-d"  onchange="aic162Date(this)"/>

		   		</tr>
		   		<tr>
							<odin:select property="aab301" label="所属行政区代码" codeType="AAB301" editor="false"  readonly="true"
							 onchange="getEab009()"/>
							<odin:select property="eab009" label="所属镇/街道" codeType="EAB009" editor="false"  onchange="getEab030()" readonly="true"/>
							<odin:select property="eab030" label="所属社区/村"  codeType="EAB030" editor="false"  readonly="true"/>
							
				</tr>
				<tr>
				<odin:select property="aac013" label="户籍性质"  readonly="true" codeType="AAC013"  />
				<odin:dateEdit property="eae007" label="待遇享受开始年月" format="Ym" required="true" readonly="false" onchange="eae007Change()"/>
				</tr>
					  	   		
		   </table>
		</odin:groupBox>
	</td>
</tr>
<tr>		
	<td>
	   <odin:groupBox title="待遇核定" >
		   	<table width="100%"  cellpadding="0" cellspacing="0" >
		   	<odin:tabLayOut/>
   				<tr>
   			    	<odin:select property="enc010"  codeType="enc010" label="人员类别"  required="true"></odin:select>
					
	   				<td colspan="2"><table><tr>
	   				<odin:hidden property="aae201" />
	   				<odin:textEdit property="aae201y" label="&nbsp&nbsp&nbsp实际缴费年限"  width="60" required="true" readonly="true"/>
	   				<odin:textEdit property="aae201m" label="&nbsp年"  width="50" readonly="true"/><td style="font:12px">月</td>
	   				</tr></table></td>

   				</tr>
   				 <tr>
 					<odin:dateEdit property="aac022_start" label="参军开始"   onchange="aac022Change()" format="Ym"/>
    				<odin:dateEdit property="aac022_end" label="参军结束"   onchange="aac022Change()" format="Ym"/>
    
		   			<odin:textEdit property="aac022" label="军龄" value='0'/> 			
		   		</tr>
   				<tr>
   					<odin:textEdit property="aic165" label="退休账户" readonly="true" required="true"/>
   					<odin:textEdit property="enc003" label="退休补贴账户" readonly="true" required="true"/> 
   					<odin:textEdit property="enc005" label="退休年限补贴账户" readonly="true" required="true"/> 
 				</tr>
   				<tr>
   					<odin:textEdit property="enc002" label="退伍账户" readonly="true" required="true"/> 
   					<odin:textEdit property="enc004" label="退伍补贴账户" readonly="true" required="true"/>		
   					<odin:textEdit property="enc006" label="退伍年限补贴账户" readonly="true" required="true"/> 		
   				</tr>
   				<tr>
		              <odin:textEdit property="nbzhje" label="农保折算金额" readonly="true" required="true"/>
		              <odin:textEdit property="nbzsns" label="农保折算年数" readonly="true" /> 
		              <odin:textEdit property="nbbfys" label="农保补发月数" readonly="true" />
                </tr>
    			<tr>
    				  <odin:textEdit property="eic009" label="核定养老金" readonly="true" required="true"/>
   					  <odin:textEdit property="eac062" label="补发月数" readonly="true" /> 
			          <odin:textEdit property="eac063" label="补发金额" readonly="true" />			      		
   				</tr>
   				  <tr>			   	 
			   		<odin:textEdit property="aae006" label="家庭地址" />
			   		<odin:textEdit property="aae007" label="邮政编码" />
			        <odin:textEdit property="aae005" label="联系电话" />			   	 		   	 		
			   </tr> 
 			   <tr>
		   			<odin:textEdit property="aae013" label="备注" />
		   			<odin:textEdit property="aic167" label="账户比例"/>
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
		   						<odin:select property="aae145" label="支付方式" codeType="aae145" value="11" required="true" filter="aaa102 in ('11')" />
		   						<td></td><td></td>
		   						<td></td><td></td>
		   					</tr>
		   				</table>
		   			</td>
		   	 	</tr>
	
	
		   		<tr>
		   			<td>	
		   		 		<table id="aaa"  cellpadding="0" cellspacing="0" width="100%">
		   			 	<odin:tabLayOut/>
		   			 		<tr>
		   						<odin:select property="aae008" label="发放银行"codeType="aae008" size="24" />
		   						<odin:textEdit property="aae010" label="银行帐号" />
		   						<td></td><td></td>
		   					</tr>	
		   				</table>
		   			</td>
		   		</tr>
		   		
		
		   		
		   		
		   	</table>
		</odin:groupBox>
	</td>
</tr>

<table width="100%">
	<tr>
		<td width="800" align="left" valign="top">
			<div id="grid1"></div>
		</td>			
	</tr>
</table>	
<table width="100%">
	<tr>
		<td width="800" align="left" valign="top">
			<div id="grid2"></div>
		</td>			
	</tr>
</table>	


<odin:editgrid property="list" applyTo="grid1" title="待遇发放项目" height="220" width="774" sm="row">
	<odin:gridDataModel>
			<odin:gridDataCol name="hz" /> 
 			<odin:gridDataCol name="aaa036" />
 			<odin:gridDataCol name="aaa037" />
 			<odin:gridDataCol name="aae019" />
 			<odin:gridDataCol name="eac062" /> 		 
 			<odin:gridDataCol name="eac063" isLast="true"/>
 			

	</odin:gridDataModel>
	<odin:gridColumnModel>
			<odin:gridColumn  header="汇总"  dataIndex="hz" width="50" hidden="true"/>
 			<odin:gridColumn id="yes" header="待遇项目代码" width="300" dataIndex="aaa036" />
 			<odin:gridColumn  header="待遇项目名称" dataIndex="aaa037"width="500" />  
 			<odin:gridColumn  header="待遇金额" dataIndex="aae019" editor="number" edited="true" width="230" />
			<odin:gridColumn  header="补发月数" dataIndex="eac062" width="100"/>
 		    <odin:gridColumn  header="补发金额" dataIndex="eac063" width="100"  editor="number" countType="sum" decimalPrecision="2"  edited="false" isLast="true" renderer="defaultSumRender" />
 			
	
	</odin:gridColumnModel>
	<odin:gridJsonData>
		{
       		data:[]
   		}
	</odin:gridJsonData>		
</odin:editgrid>

   
 <odin:gridSelectColJs name="aaa119" codeType="AAA119" ></odin:gridSelectColJs>
<odin:gridWithPagingTool property="grid4"   applyTo="grid2" title="养老保险在职职工个人年度帐户" counting="true" grouping="true" groupCol="aae001" autoFill="false"  width="786" height="330">
<odin:gridJsonDataModel>
  <odin:gridDataCol name="aaa119" />
  <odin:gridDataCol name="aae001" />   
  <odin:gridDataCol name="lastYearMoney"/>
  <odin:gridDataCol name="lastYearPersonMoney"/>  
  <odin:gridDataCol name="lastYearAccrual"/>  
  <odin:gridDataCol name="lastYearPersonAccrual"/>
  <odin:gridDataCol name="payBase"/>
  <odin:gridDataCol name="payMonths"/>
  <odin:gridDataCol name="thisYearMoney"/>
  <odin:gridDataCol name="thisYearPersonMoney"/>
  <odin:gridDataCol name="thisYearAccrual"/>  
  <odin:gridDataCol name="thisYearPersonAccrual"/>  
  <odin:gridDataCol name="laterYearMoney"/>
  <odin:gridDataCol name="laterYearPersonMoney" />   
  <odin:gridDataCol name="eia001"/> 
  <odin:gridDataCol name="eac038" />  
  <odin:gridDataCol name="eic209" />  
    <odin:gridDataCol name="eac058" />  
  <odin:gridDataCol name="eic208" isLast="true"/>
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  <odin:gridRowNumColumn />
  <odin:gridColumn  id="yes" header="账户类型" width="110" codeType="AAA119" editor="select" edited="false" dataIndex="aaa119" />
  <odin:gridColumn  header="年度" width="60" dataIndex="aae001" />
  <odin:gridColumn  header="上年末累计储存额" countType="sum" summaryRenderer="odin.defaultSumRender" width="120" dataIndex="lastYearMoney" />
  <odin:gridColumn  header="其中个人部分" width="100" dataIndex="lastYearPersonMoney" />
  <odin:gridColumn  header="上年末累计储存额利息" countType="sum" summaryRenderer="odin.defaultSumRender" width="150" dataIndex="lastYearAccrual" />
  <odin:gridColumn  header="其中个人部分" width="100" dataIndex="lastYearPersonAccrual" />
  <odin:gridColumn  header="本年缴费基数" countType="sum" summaryRenderer="odin.defaultSumRender" width="100" dataIndex="payBase" />
  <odin:gridColumn  header="本年缴费月数" countType="sum" summaryRenderer="odin.defaultSumRender" width="100" dataIndex="payMonths" />
  <odin:gridColumn  header="本年末累计缴费月数" width="100" dataIndex="eac058" />
  <odin:gridColumn  header="本年本金" countType="sum" summaryRenderer="odin.defaultSumRender"  width="80" dataIndex="thisYearMoney"/>
  <odin:gridColumn  header="其中个人部分" width="100" dataIndex="thisYearPersonMoney"/>
  <odin:gridColumn  header="本年利息" countType="sum" summaryRenderer="odin.defaultSumRender" width="80" dataIndex="thisYearAccrual"/>
  <odin:gridColumn  header="其中个人部分" width="100" dataIndex="thisYearPersonAccrual"/> 
  <odin:gridColumn  header="年末累计储存额" countType="sum" summaryRenderer="odin.defaultSumRender" width="120" dataIndex="laterYearMoney"/>
  <odin:gridColumn  header="其中个人部分" width="100" dataIndex="laterYearPersonMoney"/>
  <odin:gridColumn  header="记账利率" width="80" dataIndex="eia001"/> 
  <odin:gridColumn  header="结息截至年月" width="90" dataIndex="eac038"/>
  <odin:gridColumn  header="缴费备注" width="220" dataIndex="eic209"/>
  <odin:gridColumn  header="基数备注" width="220" dataIndex="eic208" isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
  {
        data:[]
    }
</odin:gridJsonData>    
</odin:gridWithPagingTool>

<odin:hidden property="aac001"/><!-- 人员ID -->
<odin:hidden property="aaz159"/><!-- 人员参保关系ID -->
<odin:hidden property="aaz159s"/><!-- 人员参保关系ID -->
<odin:hidden property="aae135"/><!-- 人员证件编码 -->
<odin:hidden property="aac003"/><!-- 人员姓名 -->
<odin:hidden property="aac006"/><!-- 出生日期 -->
<odin:hidden property="aac004"/><!-- 性别 -->

<odin:hidden property="params"/>
<odin:hidden property="eie002"/>
<odin:hidden property="eae032"/>

</table>
</odin:form>
</odin:base>
</body>
</html>

<tags:SysParam/>
<tags:SysCalControl/>

