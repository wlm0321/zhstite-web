<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>事业中人待遇核定</title>
<odin:head/>

<script type="text/javascript" src="EnterGovBenefitConfirm.js"></script>
<script type="text/javascript" src="canEnjoyFixBenefitStub.js"></script>
<script type="text/javascript" src="retrieveCalcRuleStub.js"></script>
<script type="text/javascript" src="checkReCalcStub.js"></script>
<script type="text/javascript" src="calcBenefitStub.js"></script>
<script type="text/javascript" src="getBankAccStub.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/oldagemgmt/enterbenefitconfirm/jiexiStub.js"></script>
<script type="text/javascript" src="query0Stub.js"></script>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>
<br><table><tr><td height="6"></td></tr></table>
<tags:BasicEmpInfo  onPersonSelected="checkEnterbenefitConfirm" />
<odin:form action="/com/insigma/siis/local/module/oldagemgmt/entergovbenefitconfirm/SaveAction.do?method=save" method="post">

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
		
   		<odin:groupBox title="待遇信息">
   			<table align="center" width="100%"> 
 				<odin:tabLayOut/>
 				 <tr>
		   			<td></td><td id="hide" style="display: none;"><odin:checkbox property="flag" label="是否预发" onclick="flagOncheck()"/></td>	
		   			<td></td><td></td><td></td><td></td>
		   		</tr> 
			   	<tr>
			   	 	<tags:BasicCorpInfoSimple required="true" dispWidth="230"/>
			   	 	<odin:dateEdit property="aic334s" label="档案记载出生年月" required="true" onchange="aic334sDate(this)"/> 
			   	</tr>
   				<tr> 
	   				<odin:select property="aic161"  codeType="aic161" label="离退休类别"  required="true" filter="aaa102 in ('20','30','22','23','24','25','26','70','71','72')"></odin:select>
     				<!--<odin:dateEdit property="aic162" label="退休时间"  required="true" onchange="aic162Date(this)"/>--> 
     				
     				<odin:select property="eac152"  codeType="eac152" label="人员类别" size="23"  required="true"/>
     				<odin:dateEdit property="eae007" label="待遇享受开始年月" format="Ym"  required="true" onchange="eae007Change()"/>   
   				</tr>
   				<tr>
   					<td colspan="2"><table><tr>
	   				<odin:hidden property="eic022"/>	
	   				<odin:textEdit property="eic022y" label="&nbsp累计缴费年限" width="58" readonly="true"/>
	   				<odin:textEdit property="eic022m" label="&nbsp年" width="50" readonly="true"/><td style="font:12px">月</td>
	   				</tr></table></td>
	   				<td colspan="2"><table><tr>
	   				<odin:hidden property="aae200" />
	   				<odin:textEdit property="aae200y" label="视同缴费年限" width="60" required="true" readonly="true"/>
	   				<odin:textEdit property="aae200m" label="&nbsp年" width="50" readonly="true"/><td style="font:12px">月</td>
	   				</tr></table></td>   				 
	   				<odin:hidden property="aae201" />
	   				<td colspan="2"><table><tr>
	   				<odin:textEdit property="aae201y" label="&nbsp&nbsp&nbsp&nbsp实际缴费年限"  width="60" required="true" readonly="true"/>
	   				<odin:textEdit property="aae201m" label="&nbsp年"  width="50" readonly="true"/><td style="font:12px">月</td>
	   				</tr></table></td>
   				</tr>
   				<tr>
   					<td colspan="2"><table><tr>
	   				<odin:hidden property="eae027"/>	
	   				<odin:textEdit property="eae027y" label="&nbsp&nbsp&nbsp&nbsp&nbsp中断年限" width="58" readonly="true"/>
	   				<odin:textEdit property="eae027m" label="&nbsp年" width="50" readonly="true"/><td style="font:12px">月</td>
	   				</tr></table></td>
	   				<odin:dateEdit property="aic162t" label="退休时间"  required="true" onchange="aic162Change()" format="Ym"/>
     				<odin:hidden property="aic162"/>
   				</tr>
   				<tr id="hide2" style="display: none;">
	   				<odin:select property="eic071" label="低保标志" codeType="eic071" size="23" readonly="true" />
	   				<td colspan="2"><table><tr>
	   				<odin:hidden property="eic016"/>	
	   				<odin:textEdit property="eic016y" label="&nbsp低保缴费年限" width="60" readonly="true"/>
	   				<odin:textEdit property="eic016m" label="&nbsp年" width="50" readonly="true"/><td style="font:12px">月</td>
	   				</tr></table></td>
	   				<odin:textEdit property="eic017" label="低保缴费系数" readonly="true" />
   				</tr>
   				<tr>
   					<odin:select property="aac019" label="特殊工种类型"  codeType="aac019" required="true"/>
   					<td colspan="2"><table><tr>
   					<odin:hidden property="eac065"/>
   					<odin:textEdit property="eac065y" label="特殊工种年限" width="58" required="true" />
   					<odin:textEdit property="eac065m" label="&nbsp年" width="50"  /><td style="font:12px">月</td>
   					</tr></table></td>
   					<td colspan="2"><table><tr>
	   				<odin:hidden property="aae204"/> 
	   				<odin:textEdit property="aae204y" label="特殊工种折算年限" width="65" required="true" /> 
	   				<odin:textEdit property="aae204m" label="&nbsp年" width="50" /><td style="font:12px">月</td> 
	   				</tr></table></td>  					
   				</tr>
   				<tr id="hide3" style="display: none;">
   					<odin:select property="aaa152" label="军转级别" codeType="aaa152" size="23" required="true"/>
   					<td colspan="2"><table><tr>
   					<odin:hidden property="aac022" />
   					<odin:textEdit property="aac022y" label="&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp军龄" width="58" required="true"/>
   					<odin:textEdit property="aac022m" label="&nbsp年" width="50" /><td style="font:12px">月</td>
   					</tr></table></td>
   					<td colspan="2"><table><tr>
   					<odin:hidden property="aae203" />
   					<odin:textEdit property="aae203y" label="&nbsp&nbsp&nbsp&nbsp军龄折算年限" width="65" required="true"/>
   					<odin:textEdit property="aae203m" label="&nbsp年" width="50" /><td style="font:12px">月</td>
   					</tr></table></td>
   				</tr>
   				<tr>
   					<odin:select property="eic024" label="军转干部" codeType="eic024" size="23"/>
   					<odin:select property="eic025" label="53年前入伍" codeType="eic025" size="23"/>
   				</tr>
   				<tr id="hide4" style="display: none;">
					<td colspan="2"><table><tr>
					<odin:dateEdit property="aae030" label="&nbsp&nbsp&nbsp&nbsp征地时间" width="55" format="Ym" readonly="true"/>
					<odin:dateEdit property="aae031" label="&nbsp——" width="55" format="Ym" readonly="true"/>
					</tr></table></td>
	   				<odin:select property="eic019" label="缴费类型" codeType="AAZ289" size="23" readonly="true"/>
	   				<td colspan="2"><table><tr>
	   				<odin:hidden property="eic020"/>	
	   				<odin:textEdit property="eic020y" label="&nbsp&nbsp&nbsp&nbsp&nbsp征地缴费年限" width="65" readonly="true"/>
	   				<odin:textEdit property="eic020m" label="&nbsp年" width="50" readonly="true"/><td style="font:12px">月</td>
	   				</tr></table></td>
   				</tr>
   				<tr>
   					<odin:select property="aaa154" label="荣誉级别" codeType="aaa154" required="true" />
			   		<odin:dateEdit property="aac054" label="荣誉时间"  onchange="aac054Date(this)" />	
			   		<odin:select property="eic026" label="技术职务" codeType="eic026"/>
   				</tr>
			   	<tr id="hide31" style="display: none;">
	     			<odin:select property="aac014" label="技术职称" codeType="aac014"/>
	     			<odin:select property="aac015" label="技术等级" codeType="AAC015" />
	     			<odin:select property="aac020" label="行政职务(级别)" codeType="AAC020"/> 
	  			</tr>
	  			<tr id="hide32" style="display: none;">
   				    <odin:select property="eic090" label="行政职务(级别)" codeType="EIC090" size="20"  />  
	     			<odin:select property="eic091" label="技术职称" codeType="EIC091" size="20"  />	     			
	     			<odin:select property="eic092" label="技术等级" codeType="EIC092"  size="20"  /> 
	  			</tr>
			   	<tr>    	   
			     	<odin:textEdit property="eic009" label="企业养老金" readonly="true" /> 
			        <odin:textEdit property="eac062" label="补发月数" readonly="true" /> 
			      	<odin:textEdit property="eac063" label="补发金额" readonly="true" />		       	
			   	</tr>
			   	<tr>    	   
			     	<odin:textEdit property="eic010" label="事业养老金" readonly="true" /> 
			        <odin:textEdit property="eic011" label="待遇差额" readonly="true" /> 
			      	<odin:textEdit property="eac067" label="补发金额" readonly="true" />		       	
			   	</tr>
			   	<tr>
					<odin:textEdit property="aic165" label="企业帐户总额" readonly="true"/>
					<odin:numberEdit property="eic006" label="个人部分" readonly="true" />
					<odin:numberEdit property="aic167" label="个人缴费所占比例" readonly="true"/>
			   	</tr>
			   	<tr>
					<odin:textEdit property="aic165s" label="事业帐户总额" readonly="true"/>
					<odin:numberEdit property="eic006s" label="个人部分" readonly="true" />
					<odin:numberEdit property="aic167s" label="个人缴费所占比例" readonly="true"/>
			   	</tr>
			   	<tr id="hide5" style="display: none;"> 
			   		<odin:select property="eab009" label="所属镇/街道" codeType="EAB009" size="23"   filter=" aaa102 not in (100,101,102,103,104,105,106,107,108,201,202,201,203,204)" onchange="eab009Change"/>
			   		<odin:select property="eab030" label="所属社区" codeType="EAB030" size="23"/>
			   		
			   </tr>
			   <tr>			   	 
			   		<odin:textEdit property="aae006" label="家庭地址" />
			   		<odin:textEdit property="aae007" label="邮政编码" />
			        <odin:textEdit property="aae005" label="联系电话" />			   	 		   	 		
			   </tr>
			   <tr>
		   			<odin:textEdit property="aae013" label="备注" colspan="5" size="74"/>	
		   		</tr>
			</table>
		</odin:groupBox>
		<odin:groupBox title="支付信息">
			<table border="0" id="myform6" align="center" width="100%"  cellpadding="0" cellspacing="0"> 
				<odin:tabLayOut/>
				 <tr>
			   	 <td colspan="6">
			   	 	<table>			   	 	
			   	 	<odin:tabLayOut></odin:tabLayOut>
			   	 	  <tr>
					  <odin:select property="aae145"  codeType="aae145" label="&nbsp&nbsp&nbsp支付方式" value="11" required="true" filter="aaa102 in ('11')"/>
					  <odin:select property="YHLX" codeType="YHLX" label="&nbsp&nbsp&nbsp发放银行选择" value="1003" data="['1001','社会保障卡银行帐户'],['1002','市民卡绑定银行帐户'],['1003','自定义帐户']" onchange="getYHLX()" />
					  <td></td><td></td> 
					  <td></td><td></td>
					  </tr>			   	 	
					  </table>				
			   	 	<table id="div_table" style="display:''">			   	 	
			   	 	<odin:tabLayOut></odin:tabLayOut>
					 <tr>
				 		<odin:select property="aae008" codeType="aae008" label="委托发放银行" size="24"/>
			   	 		<odin:textEdit property="aae010" label="银行账号"/>
			   	 		<odin:textEdit property="eaz049" label="异地开户银行"/>
					 </tr>
			   	 	 </table>
			   	 </td>
			   	</tr>
			 </table>
		</odin:groupBox> 
		<odin:hidden property="aac001"/>
		<odin:hidden property="aac004"/>
		<odin:hidden property="aac006"/>
		<odin:hidden property="aae140"/>
		<odin:hidden property="aaz159"/>
   		<odin:hidden property="iaa1data"/>
   		<odin:hidden property="iaa1resultdata"/>
   		<odin:hidden property="eie001"/>
   		<odin:hidden property="aic166"/>
   		<odin:hidden property="aic169"/>
   		<odin:hidden property="eie002"/>
   		<odin:hidden property="aic164"/>
   		<odin:hidden property="params"/>
   		<odin:hidden property="eae032"/>
   		<odin:hidden property="eae033"/>
   		<odin:hidden property="eac048"/>
   		<odin:hidden property="eac066"/>
   				
		<table width="100%">
			<tr>
				<td width="350" align="left" valign="top">
					<div id="grid1"></div>
				</td>			
				<td  align="left" valign="top">
					<div id="grid2"></div>
				</td>
			</tr>
			<tr id="hide10" style="display: none;">
				<td colspan="6"><div id="gridDiv_grid4"></div></td>
			</tr>
			<tr id="hide9" style="display: none;">
				<td colspan="6"><div id="gridDiv_grid2"></div></td>
			</tr>
			<tr id="hide6" style="display: none;">
				<td colspan="6"><div id="gridDiv_grid3"></div></td>
			</tr>
			<tr id="hide12" style="display: none;">
				<td>
					<div style="color:red;font-size:12">&nbsp; * 注意: 指数中存在大于3的指数。</div>
				</td>
			</tr>
			<tr id="hide11" style="display: none;">
				<td colspan="6"><div id="gridDiv_grid5"></div></td>
			</tr>
			<tr id="hide20" style="display: '';">
				<td colspan="6"><div id="gridDiv_grid6"></div></td>
			</tr>
		</table>

<odin:editgrid property="gridcon" applyTo="grid1" title="事业项目列表" width="378" height="250" forceNoScroll="true" afteredit="doEdit" beforeedit="doReady">
<odin:gridJsonDataModel>
  <odin:gridDataCol name="eia004" />
  <odin:gridDataCol name="aaa036"/>
  <odin:gridDataCol name="aaa037"/>
  <odin:gridDataCol name="eia008" isLast="true"/>
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  <odin:gridColumn  header="待遇项目代码" width="80" dataIndex="aaa036" />
  <odin:gridColumn  header="待遇项目名称" dataIndex="aaa037" width="160" />  
  <odin:gridColumn  header="金额" dataIndex="eia008" width="80" editor="number" decimalPrecision="2" isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>		
</odin:editgrid>

<odin:editgrid property="gridresult" applyTo="grid2" title="企业项目列表" width="398" height="250" forceNoScroll="true">
<odin:gridJsonDataModel>
  <odin:gridDataCol name="eia004" />
  <odin:gridDataCol name="aaa036"/>
  <odin:gridDataCol name="aaa037"/>
  <odin:gridDataCol name="eia008" isLast="true"/>
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  <odin:gridColumn  header="待遇项目代码" width="80" dataIndex="aaa036" />
  <odin:gridColumn  header="待遇项目名称" dataIndex="aaa037" width="160" />  
  <odin:gridColumn  header="金额" dataIndex="eia008" width="80" isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>		
</odin:editgrid>

<odin:grid property="list1" applyTo="gridDiv_grid4" title="待遇项目组成" forceNoScroll="true" width="775" height="450">
<odin:gridDataModel>
  <odin:gridDataCol name="xmzc" />
  <odin:gridDataCol name="xmmc"/>
  <odin:gridDataCol name="lbfjf"/>
  <odin:gridDataCol name="xbfjf"/>
  <odin:gridDataCol name="llbfjf" isLast="true"/>
</odin:gridDataModel>
<odin:gridColumnModel>
  <odin:gridColumn  header="项目组成" dataIndex="xmzc" width="100" />
  <odin:gridColumn  header="项目名称" dataIndex="xmmc" width="200" />
  <odin:gridColumn  header="老办法计发" dataIndex="lbfjf" width="100" />  
  <odin:gridColumn  header="新办法计发" dataIndex="xbfjf" width="100" />  
  <odin:gridColumn  header="老老办法计发" dataIndex="llbfjf" width="100" isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>
</odin:grid>

<odin:grid property="griddata" applyTo="gridDiv_grid2" title="计算过程参数" forceNoScroll="true"   width="775" height="340">
<odin:gridDataModel>
  <odin:gridDataCol name="eia004" />
  <odin:gridDataCol name="eia005"/>
  <odin:gridDataCol name="eia008" isLast="true"/>
</odin:gridDataModel>
<odin:gridColumnModel>
  <odin:gridColumn  header="规则编码" width="100" dataIndex="eia004" />
  <odin:gridColumn  header="规则名称" dataIndex="eia005" width="200" />  
  <odin:gridColumn  header="值" dataIndex="eia008" width="100" isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>
</odin:grid>

<odin:grid property="list" applyTo="gridDiv_grid3" title="个人缴费工资和个人账户明细" isFirstLoadData="false" forceNoScroll="true" width="775" height="600">
<odin:gridDataModel>
  <odin:gridDataCol name="aaz001" />
  <odin:gridDataCol name="aab001" />
  <odin:gridDataCol name="aab004" />
  <odin:gridDataCol name="aae001"/>
  <odin:gridDataCol name="eac003"/>
  <odin:gridDataCol name="aic020"/>
  <odin:gridDataCol name="eae026"/>
  <odin:gridDataCol name="eic003"/>
  <odin:gridDataCol name="eic002"/>
  <odin:gridDataCol name="hz"/>
  <odin:gridDataCol name="grzhlj" isLast="true"/>
</odin:gridDataModel>
<odin:gridColumnModel>
  <odin:gridColumn  header="" dataIndex="aaz001" hidden="true"/>
  <odin:gridColumn  header="单位编码" dataIndex="aab001" width="90"/>
  <odin:gridColumn  header="单位名称" dataIndex="aab004" width="200"/>
  <odin:gridColumn  header="年份" width="50" dataIndex="aae001" />
  <odin:gridColumn  header="月数" width="90" dataIndex="eac003" summaryRenderer="odin.defaultSumRender"/>
  <odin:gridColumn  header="缴费基数" width="100" dataIndex="aic020"/>
  <odin:gridColumn  header="省平工资" width="100" dataIndex="eae026" />
  <odin:gridColumn  header="指数" width="100" dataIndex="eic003" decimalPrecision="5" renderer="defaultSumRender"/>
  <odin:gridColumn  header="指数(补足后)" width="100" dataIndex="eic002" decimalPrecision="5" renderer="defaultSumRender"/>
  <odin:gridColumn  header="本年末个人账户累计" dataIndex="grzhlj" width="150" isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>		
</odin:grid>

<odin:grid property="list2" applyTo="gridDiv_grid5" title="低保缴费信息" counting="true" grouping="true" groupCol="hz" isFirstLoadData="false" forceNoScroll="true" width="775" height="250">
<odin:gridDataModel>
  <odin:gridDataCol name="hz" /> 
  <odin:gridDataCol name="aae001"/>
  <odin:gridDataCol name="ksyf"/>
  <odin:gridDataCol name="jsyf"/>
  <odin:gridDataCol name="eac003"/>
  <odin:gridDataCol name="aaa"/>
  <odin:gridDataCol name="eic016"/>
  <odin:gridDataCol name="eic017" isLast="true"/>
</odin:gridDataModel>
<odin:gridColumnModel>
  <odin:gridColumn  header="汇总"  dataIndex="hz" width="50" hidden="true"/>
  <odin:gridColumn  header="缴费年份" width="100" dataIndex="aae001" />
  <odin:gridColumn  header="开始缴费月份" width="100" dataIndex="ksyf"/>
  <odin:gridColumn  header="截至缴费月份" width="100" dataIndex="jsyf" />
  <odin:gridColumn  header="缴费月数" width="100" dataIndex="eac003" editor="number" edited="false" countType="sum" summaryRenderer="odin.defaultSumRender"/>
  <odin:gridColumn  header="" width="80" dataIndex="aaa" />
  <odin:gridColumn  header="低保缴费年限" width="100" dataIndex="eic016" />
  <odin:gridColumn  header="低保缴费系数" width="100" dataIndex="eic017" isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>		
</odin:grid>

<odin:grid property="list3" applyTo="gridDiv_grid6" title="事业个人帐户信息" isFirstLoadData="false" forceNoScroll="true" width="775" height="450">
<odin:gridDataModel>
  <odin:gridDataCol name="hz" /> 
  <odin:gridDataCol name="aae001"/>
  <odin:gridDataCol name="aaa111"/>
  <odin:gridDataCol name="aic020"/>
  <odin:gridDataCol name="eac028"/>
  <odin:gridDataCol name="eac029"/>
  <odin:gridDataCol name="eac030" isLast="true"/>
</odin:gridDataModel>
<odin:gridColumnModel>
  <odin:gridColumn  header="汇总"  dataIndex="hz" width="50" hidden="true"/>
  <odin:gridColumn  header="缴费年份" width="60" dataIndex="aae001" />
  <odin:gridColumn  header="月数" width="40" dataIndex="aaa111" summaryRenderer="odin.defaultSumRender"/>
  <odin:gridColumn  header="缴费基数" width="60" dataIndex="aic020"/>
  <odin:gridColumn  header="个人缴费额" width="80" dataIndex="eac028" />
  <odin:gridColumn  header="位划入部分" width="80" dataIndex="eac029"/>
  <odin:gridColumn  header="个人账户本年合计" width="100" dataIndex="eac030" isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>		
</odin:grid>

</odin:form>

<script>
	Ext.onReady(function(){		
		document.all.params.value=MDParam.param1;
		document.getElementById("hide2").style.display="";	
		document.getElementById("hide3").style.display="";
		document.getElementById("hide4").style.display="";	
		document.getElementById("hide5").style.display="";	
		document.getElementById("hide6").style.display="";
		document.getElementById("hide10").style.display="";
		odin.setSelectValue("aae145","11");
		
		if(MDParam.param1 == "RTTRMT_CALC_SYZRQY"){
			odin.loadDataForSelectStore('aae008','AAE008',null,"aaa102 in ('1000','2020','3000','4000','5000','6000','7000')");
			odin.loadDataForSelectStore('aac014','AAC014',null,"(aaa105='10' or aaa105 is null)");	
			document.getElementById("hide31").style.display="";		
		}
				
		if(MDParam.param1 == "RTTRMT_CALC_SYZRSY"){
		    document.getElementById("hide").style.display="";
			odin.loadDataForSelectStore('aae008','AAE008',null,"aaa102 in ('1000','2020','3000','4000','5000','7000')");	
			odin.loadDataForSelectStore('aac014','AAC014',null,"(aaa105='11' or aaa105 is null)");	
			document.getElementById("hide32").style.display="";	
		}
								
		
	});
	
	function findadvanceSuccess(response){
		if(response.data){			
			document.all.flag.checked=true;				
		} else if (response.data){						
			document.all.flag.checked=false;			
		}
	}
			
	function findadvancefail(response){
		odin.showErrorMessage(response);
	}
	
	
</script>
</odin:base>
</body>
</html>
 <tags:SysCalControl/>
 <tags:SysParam />

