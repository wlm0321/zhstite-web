<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<% 
	String eab009 = new UserAreaRef().getUserDescription();
	if(SysUtil.getCacheCurrentUser().getUser().getOperatorname().equals("13800279")){
	eab009="20";
	}
	YearPolicyParaBS yearPolicyParaBS = new YearPolicyParaBS();
	Double zhekoubili = yearPolicyParaBS.getYearPolicyPara("78",new SysCal().getOpym());
	String begin = DateUtil.dateToCompactString(new HBUtil().getSysdate()).substring(0,6);
	String end =  DateUtil.dateToCompactString(new com.insigma.odin.framework.util.DateUtil().addMonths(new HBUtil().getSysdate(),3)).substring(0,6);

%>

<%@page import="com.insigma.siis.local.common.UserAreaRef"%>
<%@page import="com.insigma.odin.framework.persistence.HBUtil"%>
<%@page import="com.insigma.siis.local.util.DateUtil"%>

<%@page import="com.insigma.siis.local.business.common.bs.YearPolicyParaBS"%>
<%@page import="com.insigma.siis.local.util.SysCal"%>
<%@page import="com.lbs.leaf.cp.util.SysUtil"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>医保一次性移交</title>
<odin:head/>
<tags:BasicExcelReadAndExp/>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>
<script type="text/javascript">
	function changeMargin()
	{
	   document.getElementById("org").style.marginTop="0px";
	}
</script>
<script type="text/javascript" src="checkPersonBatchInsureInfoStub.js"></script>
<script type="text/javascript" src="getEaa023Stub.js"></script>
<script type="text/javascript" src="medicareback.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/common/readexcel.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/organizationmgmt/common/common.js"></script>
<tags:ShortcutKey/>
<table>
	<tr>
		<td height="26" >&nbsp;</td>
	</tr>
</table>
<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar  text="221医保(<u>P</u>)"  handler="dayi1" iconCls="iconToolBarBtnPrint"/>
	<odin:buttonForToolBar  text="自由职业(<u>P</u>)"  handler="dayi2" iconCls="iconToolBarBtnPrint"/>
	<odin:buttonForToolBar  text="企业(<u>P</u>)"  handler="dayi3" iconCls="iconToolBarBtnPrint"/>
	<odin:buttonForToolBar  text="改制(<u>P</u>)"  handler="dayi4" iconCls="iconToolBarBtnPrint"/>	
	<odin:buttonForToolBar  text="自由职业补差(<u>P</u>)"  handler="dayi5" iconCls="iconToolBarBtnPrint"/>	
	<odin:buttonForToolBar text="清屏(<u>C</u>)"  handler="clear" iconCls="iconToolBarBtnClearall"/>
	<odin:buttonForToolBar  text="盘片导入(<u>X</u>)"  handler="excuteExcel" />	
	<odin:buttonForToolBar isLast="true" text="保存(<u>S</u>)"  handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>
<odin:keyMap property="testAddKey2">
	<odin:keyMapItem key="X" alt="true"  fn="excuteExcel" isLast="true"></odin:keyMapItem>
</odin:keyMap>


<odin:form action="/com/insigma/siis/local/module/fundcollection/medicareback/SaveAction.do?method=save" method="post">
	<tags:BasicEmpInfo onPersonSelected="findPersonInfo" onPersonCleared="" />
	<table width="100%"><tr>
     <td>
		<odin:groupBox title="单位信息">
			<table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
			   <tr>
			     <tags:BasicCorpInfoSimple dispWidth="550" selectSuccess="checkUnitsInsuresState" selectFailure="orgSearch"/>
			  	   <odin:hidden property="aab001_" />
				   <odin:hidden property="aab004_" />
			   </tr>			    		   
			</table>
		</odin:groupBox>		
     </td>
  </tr>
		<tr>
			<td><odin:groupBox title="查询条件">
				<table border="0" id="myform1" align="center" width="100%" cellpadding="0" cellspacing="0">
					<tr>
						<odin:select property="aaa121" label="75周岁业务类型" editor="false"   data="['A20062','医疗[1000]'],['A20054','医疗[500]'],['A21021','医疗4%[31.74]'],['A21020','医疗4%[26.9]']"  value="A20062" required="true" />
						<odin:numberEdit property="aaa122" label="补年限补缴比例"  value="0.035" decimalPrecision="3" readonly="true" required="true" />
						<odin:numberEdit property="aaa123" label="中断补缴比例"   value="0.055" decimalPrecision="3" readonly="true"  required="true" />
					</tr>
					<tr>
					   <odin:select property="eaz133" label="汇总方式" codeType="EAZ133"    required="true"></odin:select>
						<odin:select property="aab033" label="征收方式" editor="false" data="['2','税务征收'],['3','经办机构自收']" required="true" onchange="setAab033"/>
						<odin:select property="eaa035" label="缴费方式" codeType="EAA035"  readonly="true" required="true"></odin:select>	
				   </tr>
				   <tr>
					   <odin:numberEdit property="aic020" label="目前医保基数"     required="true"/>
				   		<odin:numberEdit property="aic013" label="改制企业供养补助"  value="0"   required="true"/>
				   		<odin:numberEdit property="aae002" label="移交年月"  onchange="checkAae002()" value="<%=begin %>" />   	
				   </tr>
				    <tr>
					   <odin:numberEdit property="aae003" label="截止收款日期"     required="true" />
					   <odin:select property="eab009" label="乡镇街道"    codeType="EAB009" value="<%=eab009 %>"/>
					   <!--<odin:numberEdit property="eaa125" label="打折比例" readonly="true" value="<%=zhekoubili.toString() %>" required="true" />
					   --><odin:select property="eaa125" label="打折比例" value="0" data="['0','0%'],['1','100%']"></odin:select>
				   		<odin:hidden property="aae135" />
				   		<odin:hidden property="aac003" />
				   		<odin:hidden property="aac001_1" />
				   		<odin:hidden property="begin" value="<%=begin %>"/>
				   		<odin:hidden property="end" value="<%=end %>"/>
				   </tr>
		
				</table>
			</odin:groupBox></td>
		</tr>		
	</table>
	
	
	<table width="100%">
        <tr valign="top">
         <td>
			<odin:groupBox title="盘片导入(盘片格式<序号> <姓名>  <身份证> <中断月份> <移交年月>" >
				<table  border="0" id="yw2" align="center" width="100%"  cellpadding="0" cellspacing="0">
				   <tr>
				     <td><input type="file" id="upfile" name="upfile" size="70" onchange="excuteExcel()"/></td>
				   </tr>			    		   
				</table>
			</odin:groupBox>
        </td>
       </tr>   
         <tr valign="top">
            <td>
               <div id="div_ac01"></div>
            </td>
        </tr>          
</table>
	
	<odin:toolBar property="myToolBar1">
						<odin:separator />
						<odin:fill></odin:fill>  
						<odin:separator />
						<odin:buttonForToolBar text="导出EXCEL" handler="expExcelData2" isLast="true"></odin:buttonForToolBar> 
			</odin:toolBar>	
<odin:gridSelectColJs name="eac070" codeType="EAC070" ></odin:gridSelectColJs>	
<odin:editgrid property="ac01" applyTo="div_ac01" topBarId="myToolBar1"  title="" width="780" height="350" autoFill="false" >
<odin:gridJsonDataModel>
  <odin:gridDataCol name="check" />
  <odin:gridDataCol name="num" />
  <odin:gridDataCol name="aac001"/>
  <odin:gridDataCol name="aac003"/>
  <odin:gridDataCol name="aae135" /> 
  <odin:gridDataCol name="eac070"/> 
  <odin:gridDataCol name="aic162"/>
  <odin:gridDataCol name="aic001"/>
   <odin:gridDataCol name="aic002"/>
   <odin:gridDataCol name="aic010"/> 
   <odin:gridDataCol name="aic003"/>
   <odin:gridDataCol name="aic011"/>
   <odin:gridDataCol name="aic004"/>
   <odin:gridDataCol name="aic012"/>
   <odin:gridDataCol name="aae002"/>
   <odin:gridDataCol name="aic013"/>
  <odin:gridDataCol name="error" isLast="true"/> 
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  <odin:gridRowNumColumn />
  <odin:gridColumn  header="selectall" gridName="ac01"  dataIndex="check" width="30" editor="checkbox" edited="true"/>
  <odin:gridColumn  id="yes" header="序号"  dataIndex="num" width="50"/>
  <odin:gridColumn  header="人员id" dataIndex="aac001" width="80" edited="false" hidden="true"/>
  <odin:gridColumn  header="身份证号" dataIndex="aae135" width="120" edited="false" />
  <odin:gridColumn  header="姓名"  dataIndex="aac003" width="60" edited="false"/>
  <odin:gridColumn  header="享受待遇状态" width="60" dataIndex="eac070"  editor="select" codeType="EAC070" edited="false"/>
  <odin:gridColumn  header="退休时间"  dataIndex="aic162" width="80" edited="false"/>
  <odin:gridColumn  header="移交年月"  dataIndex="aae002" width="80" edited="false"/>
  <odin:gridEditColumn  header="养老缴费月数"  dataIndex="aic001" width="80" editor="text" edited="true"/>
  <odin:gridEditColumn  header="至75周岁月数" dataIndex="aic002" width="80" editor="text" edited="true" />
  <odin:gridEditColumn  header="补75周岁金额" dataIndex="aic010" width="80" editor="text" edited="true" />
  <odin:gridEditColumn  header="补年限月数" dataIndex="aic003" width="80" editor="text" edited="true" />
  <odin:gridEditColumn  header="补年限金额" dataIndex="aic011" width="80" editor="text" edited="true" />
  <odin:gridEditColumn  header="中断月数" dataIndex="aic004" width="80" editor="text" edited="true" />
  <odin:gridEditColumn  header="补中断金额" dataIndex="aic012" width="80" editor="text" edited="true" />
   <odin:gridColumn  header="改制企业供养补助"  dataIndex="aic013" width="80" edited="false"/>
  <odin:gridColumn  header="错误信息" dataIndex="error" isLast="true" width="500" edited="false"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>		
</odin:editgrid>	
	
	
	
	

</odin:form>
</odin:base>
<script type="text/javascript">
Ext.onReady(function(){
	getEaa023t();
	odin.setSelectValue('aab033', "3");
	odin.setSelectValue('eaz133', "2");
	setAab033();
	time();

});
</script>
</body>
</html>
<tags:SysParam/>
<tags:SysCalControl/>

