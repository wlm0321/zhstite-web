<%@ page language="java" contentType="text/html; charset=GBK" pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
 
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>生育医疗费查询</title>
<script type="text/javascript" src="BenefitQuery.js"></script>
<%
	response.setHeader("Pragma","No-cache") ;
	response.setHeader("Cache-Control","no-cache");
	response.setDateHeader("Expires", 0);
%>
<odin:head/>
<tags:SysParam />
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>
<odin:window src="/sys/excel/simpleExpExcelWindow.jsp" title="导出数据" id="simpleExpWin" height="160"></odin:window>
<tags:BasicExcelReadAndExp/>
<tags:ShortcutKey/>
   <tags:BasicEmpInfo  onPersonSelected="getPersonnelPropertys"  onPersonCleared="qingKong"/>
   	  <odin:hidden property="akc021"/>
	  	
       <odin:groupBox title="查询条件">
			<table border="0" id="myform1" align="center" width="98%"  cellpadding="0" cellspacing="0">
			   <tr>
			     <odin:textEdit property="eke054" label="年度" maxlength="4" size="16"/> 
			     <td colspan="3">
			        <table align="center">
			           <tr>
			              <odin:dateEdit property="ake010beg" label="结算时间"  onchange="changeAae010beg(this)" size="10"/>
			              <td>----</td>
			              <odin:dateEdit property="ake010end" size="10" onchange="changeAae010end(this)"/>
			           </tr>
			        </table>
			     </td>
			     <odin:select property="bxfs" editor="true" data="['1','门诊'],['2','住院']"  label="就诊方式" colspan="3" size="13"></odin:select>
			   </tr> 
			   <tr> 
			      <odin:select property="aka030" label="结算类型" codeType="AKA030" filter="AAA102 in ('1','2')" size="13"/> 
			      <td > <odin:select property="aka0771" label="退费标志"  codeType="AKA077"    size="15"/></td>		      
			      <td align="right"><odin:button text="查询" handler ="getMedicalAccountInfoByCondition"/></td>  
			   </tr>
			</table>
	    </odin:groupBox>    
        <table><tr><td><div id="gridDiv_grid7"></div></td></tr></table>


<odin:toolBar property="myToolBar1">
<odin:fill></odin:fill>
<odin:buttonForToolBar text="导出报销记录EXCEL" handler="expPersonInfo" isLast="true"  ></odin:buttonForToolBar>
</odin:toolBar>


<odin:gridSelectColJs name="aaa121" codeType="AAA121" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="ezd001" codeType="EZD001" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aac031" codeType="AAC031" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aac013" codeType="AAC013" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="eac066" codeType="EAC066" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="ead001" codeType="EAD001" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aac008" codeType="AAC008" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="eac070" codeType="EAC070" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="eac086" codeType="EAC086" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aae140" codeType="AAE140" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aaz289" codeType="AAZ289" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aab033" codeType="AAB033" ></odin:gridSelectColJs>

<odin:gridSelectColJs name="eae020" codeType="eae020" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aka030" codeType="AKA030" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aka130" codeType="AKA130" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aka077" codeType="AKA077" ></odin:gridSelectColJs>

<odin:gridSelectColJs name="ake013" codeType="AKE013" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="amc026" codeType="AMC026" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aae101" codeType="AAE101" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aae008" codeType="AAE008" ></odin:gridSelectColJs>

<odin:gridWithPagingTool property="kc25" applyTo="gridDiv_grid7" topToolBar="myToolBar1" autoFill="false" title="人员生育医疗费明细" pageSize="200" 
      url="/common/pageQueryAction.do?method=query" width="785" height="400" isFirstLoadData="true" forceNoScroll="false">
<odin:gridJsonDataModel>
  <odin:gridDataCol name="costlist" />
  <odin:gridDataCol name="aaz3081" />
  <odin:gridDataCol name="aka130" />
  <odin:gridDataCol name="aka030" />
  <odin:gridDataCol name="aae044" />
  <odin:gridDataCol name="akb020" />
  <odin:gridDataCol name="aaz216" />
  <odin:gridDataCol name="akc194"/> 
  <odin:gridDataCol name="aae030" /> 
  <odin:gridDataCol name="aae031" />
  <odin:gridDataCol name="akc264" />
  
  <odin:gridDataCol name="ekc005" />
  <odin:gridDataCol name="amc020" />
  <odin:gridDataCol name="amc028" />
  <odin:gridDataCol name="aac003" />
  <odin:gridDataCol name="aae135" />

  <odin:gridDataCol name="ekb065" />
  <odin:gridDataCol name="ekb066" />
  <odin:gridDataCol name="akb067" /> 
  <odin:gridDataCol name="ake038" />
  <odin:gridDataCol name="ake039" />
  <odin:gridDataCol name="ake029" /> 
  <odin:gridDataCol name="eke133" /> 
  <odin:gridDataCol name="ake035" />
  <odin:gridDataCol name="ake034" />
  <odin:gridDataCol name="ake036" />
  
  <odin:gridDataCol name="ake046" />
  
  <odin:gridDataCol name="ake026" />
  <odin:gridDataCol name="eke024" />
  <odin:gridDataCol name="sbzf" />
  <odin:gridDataCol name="ake043" />
  <odin:gridDataCol name="ake032" />
  
  <odin:gridDataCol name="aka077" />
  
  <odin:gridDataCol name="eke134" />
  <odin:gridDataCol name="eke048" />
  <odin:gridDataCol name="eke046" />
  <odin:gridDataCol name="eke045" />
  <odin:gridDataCol name="eke045" />
  <odin:gridDataCol name="eke045" />

  <odin:gridDataCol name="feiyong"/>
  <odin:gridDataCol name="ame001"/>
  <odin:gridDataCol name="amc026"/>
  <odin:gridDataCol name="aae101"/>
  <odin:gridDataCol name="eac101"/>
  <odin:gridDataCol name="aae008"/>
  <odin:gridDataCol name="aae009"/>
  <odin:gridDataCol name="aae010"/> 
  <odin:gridDataCol name="aaz285" isLast="true"/>
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  <odin:gridRowNumColumn />
  <odin:gridColumn  header="结算事件ID" dataIndex="aaz3081" hidden="true" width="60" hidden="true"/> 
  <odin:gridColumn  header="打印" width="45" dataIndex="aaz3081" edited="false" renderer="opsenoToRollbackUrl" align="center"/>
  <odin:gridColumn  header=" " width="20" dataIndex="aka077"  codeType="AKA077" editor="select" edited="false" hidden="false" />
  <odin:gridColumn  header="姓名" width="50" dataIndex="aac003" align="center"/>
  <odin:gridColumn  header="身份证号" width="120" dataIndex="aae135" align="center"/>
  
  <odin:gridColumn  header="医疗类别" width="60" dataIndex="aka130"  codeType="AKA130" editor="select" edited="false" align="center"/>
  <odin:gridColumn  header="结算类型" width="60" dataIndex="aka030"  codeType="AKA030" editor="select" edited="false" align="center"/>
  <odin:gridColumn  header="费用明细" width="60" dataIndex="aaz216" renderer="openToStop" />   
  <odin:gridColumn  header="结算单" width="50" dataIndex="aae283" hidden="true" align="center"/> 
  <odin:gridColumn  header="就诊医院" width="140" dataIndex="aae044" />
  <odin:gridColumn  header="医院编码" width="80" dataIndex="akb020"  align="center"/> 
  <odin:gridColumn  header="结算时间" dataIndex="akc194" width="120"  align="center"/>
  <odin:gridColumn  header="开始时间" width="60" dataIndex="aae030" align="center"/>
  <odin:gridColumn  header="终止时间" width="60" dataIndex="aae031" align="center" />
  <!-- 20190816根据秀洲医保要求新加入5个显示字段:ekc005\amc020\amc028\aac003\aae135 -->
  <odin:gridColumn  header="临床诊断" width="60" dataIndex="ekc005" />
  <odin:gridColumn  header="生育发生日期" width="120" dataIndex="amc020" align="center"/>
  <odin:gridColumn  header="胎儿数" width="50" dataIndex="amc028" align="center"/>
  
  <odin:gridColumn  header="总费用" width="60" dataIndex="akc264" align="right"/>
  <odin:gridColumn  header="当年账户" width="60" dataIndex="ake034" hidden="true" />
  <odin:gridColumn  header="历年账户" width="60" dataIndex="ake036" hidden="true" />
  <odin:gridColumn  header="共济账户" width="60" dataIndex="ake046" hidden="true" />
  <odin:gridColumn  header="个人账户支出" width="80" dataIndex="ake038"  hidden="true" />
  <odin:gridColumn  header="统筹基金" width="60" dataIndex="ake039" hidden="true" />
  <odin:gridColumn  header="公务员补助" width="60" dataIndex="ake035" hidden="true" />
  <odin:gridColumn  header="单位补助" width="60" dataIndex="ake026" hidden="true" /> 
  <odin:gridColumn  header="二乙基金" width="60" dataIndex="ake032" hidden="true" /> 
  <odin:gridColumn  header="劳模基金" width="60" dataIndex="eke024" hidden="true" />
  <odin:gridColumn  header="离休基金" width="60" dataIndex="ake043" hidden="true" />
  <odin:gridColumn  header="残保基金" width="60" dataIndex="eke048" hidden="true" />
  <odin:gridColumn  header="优抚基金" width="60" dataIndex="eke046" hidden="true" />
  <odin:gridColumn  header="民政救助" width="60" dataIndex="eke045" hidden="true" />
  <odin:gridColumn  header="补充支付" width="60" dataIndex="ake029" hidden="true" />
  <odin:gridColumn  header="大病保险" width="60" dataIndex="ake029" hidden="true" />
  <odin:gridColumn  header="普通大病保险" width="80" dataIndex="eke133" hidden="true" />
  <odin:gridColumn  header="生育基金" width="60" dataIndex="ame001" align="right"/>
  <odin:gridColumn  header="自负现金" width="60" dataIndex="ekb065" align="right"/>
  <odin:gridColumn  header="自费现金" width="60" dataIndex="ekb066" align="right"/>
  <odin:gridColumn  header="现金支付" width="60" dataIndex="akb067" align="right"/>
  <odin:gridColumn  header="社保支付" width="60" dataIndex="akb067" hidden="true" />
  <odin:gridColumn  header="补充大病" width="60" dataIndex="akb067" hidden="true" />

  <odin:gridColumn  header="生育津贴类型" width="160" dataIndex="amc026" codeType="AMC026" editor="select" edited="false"/>
  <odin:gridColumn  header="是否符合计生政策" width="100" dataIndex="aae101" codeType="AAE101" editor="select" edited="false" align="center" />
  <odin:gridColumn  header="联系电话" width="80" dataIndex="eac101" hidden="false" align="center" />
  <odin:gridColumn  header="银行类型" width="80" dataIndex="aae008" 	codeType="AAE008" editor="select" edited="false" align="center"/>
  <odin:gridColumn  header="开户名" width="60" dataIndex="aae009" align="center"/>
  <odin:gridColumn  header="银行账号" width="140" dataIndex="aae010" align="center"/>
  <odin:gridColumn  header="结算流水号" width="70" dataIndex="aaz216" align="center"/>
  <odin:gridColumn  header="原结算流水号" width="80" dataIndex="aaz285"  align="center" isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>
</odin:gridWithPagingTool>

</odin:base>


</body>
</html>
<tags:SysCalControl/>
<tags:SysParam/>

