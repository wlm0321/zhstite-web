<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<% 
	String eab009 = new UserAreaRef().getUserDescription();
	if(SysUtil.getCacheCurrentUser().getUser().getOperatorname().equals("13800279")){
	eab009="20";
	}
	System.out.print(eab009);
%>

<%@page import="com.insigma.siis.local.common.UserAreaRef"%>
<%@page import="com.lbs.leaf.cp.util.SysUtil"%>
<html>
<head>
<title>退役军人补缴医保缴费年限申请</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="veteransyear2020.js"></script>
<script type="text/javascript" src="getOrgStub.js"></script>
<script type="text/javascript" src="calculateStub.js"></script>
<script type="text/javascript" src="getMedicareMonthStub.js"></script>
<script type="text/javascript" src="getInsurStub.js"></script>
<script type="text/javascript" src="injoyStub.js"></script>
<script type="text/javascript" src="cheakyibaoStub.js"></script>
<script type="text/javascript" src="getTy01Stub.js"></script>

</head>
<body>
<odin:base>
<odin:form   action="/com/insigma/siis/local/module/fundcollection/Veteransyear2020/SaveAction.do?method=save" method="post">
<br/><table><tr><td height="8"></td></tr></table>
<tags:BasicEmpInfo onPersonSelected="doSelect" onPersonCleared="doReset"/>
<tags:ShortcutKey/>
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text=""/>
	<odin:fill/>
	<odin:buttonForToolBar  text="医疗参保(<U>J</U>)" handler="injoyyl" />
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar  text="清屏(<U>C</U>)" handler="clear" iconCls="iconToolBarBtnClearall"/>
	<odin:buttonForToolBar  text="计算(<U>C</U>)" handler="compute" iconCls="iconToolBarBtnCompute"/>
	<odin:buttonForToolBar isLast="true" text="保存(<U>S</U>)" handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>
<tags:SysParam/>
<table width="100%" >     
<tr>
	<td>
	<odin:groupBox title="人员参保信息"> 
			   		
      <table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
       <tr>	   
   		<tags:BasicCorpInfoSimple selectSuccess="getOrgInfo" dispWidth="490" selectFailure="orgSearch" />
   		<odin:hidden property="aae140"/>
   		<odin:hidden property="aac003" />
   		<odin:hidden property="aac004" />
   	  </tr>
   	 </table>
 
   
	 <table>	
	   <tr>
	        <odin:select property="aaa121" label="业务类型" data="['Y10013','退役军人医保补缴']"  value="Y10013" readonly="true" required="true"></odin:select>
	   		<odin:numberEdit property="month" disabled="true"  label="政策规定月数" />
	   		<odin:numberEdit property="eac003"  label="医保月数" onchange="changeAic003()"/>
	   		  
	   </tr>
	    <tr>
			<odin:dateEdit property="aac030_fy" label="服役开始时间" readonly="true"></odin:dateEdit>
			<odin:dateEdit property="aac031_fy" label="服役结束时间" readonly="true"></odin:dateEdit>
			<odin:numberEdit property="month_fy" label="服役月数" readonly="true"/>
		</tr>
		<tr>
			<odin:dateEdit property="aac030_az" label="安置开始时间" format="Ym" readonly="true"></odin:dateEdit>
			<odin:dateEdit property="aac031_az" label="安置结束时间" format="Ym" readonly="true"></odin:dateEdit>
			<odin:numberEdit property="month_az" label="安置月数" readonly="true"/>
		</tr>
		<tr>
			<odin:numberEdit property="tydjnx"  label="核算断缴月份" readonly="true"/>
			<odin:numberEdit property="tystnx"  label="折算成视同年限" readonly="true"/>
	   		<odin:numberEdit property="tybjnx"  label="可补缴月数" onchange="changetybjnx()"/>
		</tr>
	   <tr>
	   		<odin:select property="aab033" editor="false" data="['2','税务征收'],['3','经办机构自收']"  onchange="setAab033" label="征收方式" required="true" invalidText="征收方式不能为空" />
	   		<odin:select property="eaa035" codeType="EAA035" value="2" label="缴费方式" readonly="true" required="true" invalidText="缴费方式不能为空"/>
	        <odin:select property="eaz133" codeType="EAZ133" value="2" label="汇总结算方式"  required="true" invalidText="汇总结算方式不能为空"/>
	   </tr>
	    <tr>
	    	<odin:select property="nd" label="缴费年度" data="['2019','2019'],['2020','2020'],['2021','2021']" required="true"/>
	    	<odin:numberEdit property="ybkb"  label="医保核定可补月数（参考）" readonly="true"/>
	    	<odin:select property="aab301" label="行政区划" codeType="aab301" required="true" filter="aaa102 in('330400','330402','330411','330403')"/>
		</tr>
	  </table>
	  <odin:hidden property="aic003" /><!--最大补缴月数-->
	  <odin:hidden property="aac001" />
	  <odin:hidden property="aaz157" /> 
	  <odin:hidden property="aaz159" />
	  <odin:hidden property="eab009" />
	  <!--<odin:hidden property="ezd001" value="24" />-->
	  <odin:hidden property="ezd001" value="20" />
	  <odin:hidden property="aaa115" value="81"/>
 	</odin:groupBox>                   		
	</td>	
</tr> 
</table>
<div id="div_grid2"></div>
<odin:groupBoxNew  property="hidd" contentEl="div_grid2">
	<odin:gridSelectColJs name="aae140" codeType="AAE140" ></odin:gridSelectColJs>
	<odin:gridSelectColJs name="ezd001" codeType="EZD001" ></odin:gridSelectColJs>
	<odin:gridSelectColJs name="aab033" codeType="AAB033" ></odin:gridSelectColJs>
	<odin:editgrid property="grid1" title="" width="795" height="180" applyTo="div_grid2">
		<odin:gridJsonDataModel>
			<odin:gridDataCol name="aaz157" />
			<odin:gridDataCol name="aaz159" />
			<odin:gridDataCol name="aac003" />
			<odin:gridDataCol name="aae140" />
			<odin:gridDataCol name="ezd001" />
			<odin:gridDataCol name="aab033" />
			<odin:gridDataCol name="aic020" />
			<odin:gridDataCol name="eaa048" />
			<odin:gridDataCol name="aic003" />
			<odin:gridDataCol name="eaz036" />
			<odin:gridDataCol name="eaz037" isLast="true" />
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
			<odin:gridColumn header="委托关系ID" width="20" dataIndex="aaz157" hidden="true"/>
			<odin:gridColumn header="参保关系ID" width="20" dataIndex="aaz159" hidden="true"/>
			<odin:gridColumn header="姓名" width="100" dataIndex="aac003" hidden="true"/>
			<odin:gridColumn header="险种" width="100" dataIndex="aae140" editor="select" edited="false"/>
			<odin:gridColumn header="特殊标志" width="60" dataIndex="ezd001" editor="select" edited="false"/>
			<odin:gridColumn header="征收方式" width="120" dataIndex="aab033" editor="select" codeType="AAB033" edited="false" />
			<odin:gridColumn header="缴费基数" width="70" dataIndex="aic020" editor="text" edited="true" />
			<odin:gridColumn header="划账基数" width="70" dataIndex="eaa048"  hidden="true" editor="text" edited="true" />
			<odin:gridColumn header="补缴月数" width="40" dataIndex="eac003" editor="text" edited="true"/>
			<odin:gridColumn header="起始年月" width="100" dataIndex="eaz036" editor="text" edited="true" hidden="true"/>
			<odin:gridColumn header="结束年月" width="100" dataIndex="eaz037" editor="text" edited="true" hidden="true" isLast="true" />
		</odin:gridColumnModel>
		<odin:gridJsonData>
			{data:[]}
		</odin:gridJsonData>
	</odin:editgrid>
</odin:groupBoxNew>
</odin:form>
<div id="div_grid1"></div>           
<odin:editgrid property="grid2" width="795" height="240" applyTo="div_grid1">
		<odin:gridJsonDataModel>
			<odin:gridDataCol name="aae140" />
			<odin:gridDataCol name="aic020" />
			<odin:gridDataCol name="aic020_s" />
			<odin:gridDataCol name="eaa048" />
			<odin:gridDataCol name="eac003" />
			<odin:gridDataCol name="eaz036" />
			<odin:gridDataCol name="eaz037" />
			<odin:gridDataCol name="aae022" />
			<odin:gridDataCol name="aae023" />
			<odin:gridDataCol name="aae020" />
			<odin:gridDataCol name="aae021" />
			<odin:gridDataCol name="aae024" />
			<odin:gridDataCol name="aae025" />
			<odin:gridDataCol name="aae026" />
			<odin:gridDataCol name="aae027" />
			<odin:gridDataCol name="aae028" />
			<odin:gridDataCol name="aae029" />
			<odin:gridDataCol name="ezd001" />
			<odin:gridDataCol name="aae058_s"  />
			<odin:gridDataCol name="aae058" isLast="true" />
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
			<odin:gridColumn header="险种" width="40" dataIndex="aae140" editor="select" />
			<odin:gridColumn header="特殊标志" width="40" dataIndex="ezd001" editor="select" />
			<odin:gridColumn header="缴费基数" width="40" dataIndex="aic020" />
			<odin:gridColumn header="缴费月基数" width="40" dataIndex="aic020_s" />
			<odin:gridColumn header="划账基数" width="40" hidden="true" dataIndex="eaa048" />
			<odin:gridColumn header="月数" width="30" dataIndex="eac003" />
			<odin:gridColumn header="起始年月" width="40" dataIndex="eaz036" hidden="true"/>
			<odin:gridColumn header="结束年月" width="40" dataIndex="eaz037" hidden="true" />
			<odin:gridColumn header="单位应缴" width="60" hidden="true" dataIndex="aae020" />
			<odin:gridColumn header="单位划账" width="60" hidden="true" dataIndex="aae021" />
			<odin:gridColumn header="个人应缴" width="60" hidden="true" dataIndex="aae022" />
			<odin:gridColumn header="个人划账" width="60" hidden="true"  dataIndex="aae023" />
			<odin:gridColumn header="财政应缴" width="60" dataIndex="aae024" hidden="true"/>
			<odin:gridColumn header="财政划账" width="60" dataIndex="aae025" hidden="true" />
			<odin:gridColumn header="个人账户应缴统筹金额"  width="60" dataIndex="aae026" hidden="true"/>
			<odin:gridColumn header="个人账户应缴筹划账金额"  width="60" dataIndex="aae027"hidden="true" />
			<odin:gridColumn header="其他来源二应缴金额" width="60"  dataIndex="aae028" hidden="true"/>
			<odin:gridColumn header="其他来源二应缴划账户金额" width="60"  dataIndex="aae029"hidden="true" />
			<odin:gridColumn header="个账总金额" width="60"  dataIndex="aae058_s"/>
			<odin:gridColumn header="缴费总金额" width="40" dataIndex="aae058" isLast="true" />
		</odin:gridColumnModel>
		<odin:gridJsonData>
			{data:[]}
		</odin:gridJsonData>
	</odin:editgrid>	
<script>
		Ext.onReady(function(){		

			odin.ext.getCmp('hidd').hide();
			odin.setSelectValue('aaa121','Y10013');
			document.all.aab001.value ='000093'; //'130997';
			aab001Change();

			if(document.all.eab009.value == null || document.all.eab009.value == ""){
				odin.setSelectValue('aab033', "3");
				odin.setSelectValue('eaa035', "2");
				odin.setSelectValue('eaz133', "2");
			}else{
				odin.setSelectValue('aab033', "3");
				odin.setSelectValue('eaa035', "2");
				odin.setSelectValue('eaz133', "2");
			}
		});
</script>

</odin:base>
</body>
</html>
<tags:SysCalControl/>

