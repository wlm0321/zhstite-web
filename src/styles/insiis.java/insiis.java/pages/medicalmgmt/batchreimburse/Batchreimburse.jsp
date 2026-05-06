<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%@ taglib uri="/WEB-INF/sicp3.tld" prefix="sicp3"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>批量报销</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="batchreimburse.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/common/readexcel.js"></script>
</head>
<body>
<odin:base>
<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
	<odin:fill/>
	<odin:buttonForToolBar text="清空(<u>Q</u>)"  handler="doDeleteall" iconCls="iconToolBarBtnClearall"/>	
	<odin:buttonForToolBar text="导入(<u>D</u>)"  handler="doInsert" iconCls="iconToolBarBtnClearall"/>	
	<odin:buttonForToolBar text="计算并保存(<u>D</u>)"  handler="doCalcAndSave" iconCls="iconToolBarBtnClearall"/>
	<odin:buttonForToolBar isLast="true" text=""/>
</odin:toolBar>
<br>
<br>
<odin:form action="/com/insigma/siis/local/module/medicalmgmt/batchreimburse/DoInsertAction.do?method=doInsert" method="post">
<odin:hidden property="logStore" />
<odin:hidden property="handleStep" />
<odin:groupBox title="盘片导入(盘片格式<住院结算号><结算序号><医院编号><个人编号><姓名><性别>...)">
		<table border="0" id="yw1" align="center" width="100%"  cellpadding="0" cellspacing="0">
	   	<tr>
	     	<td><input type="file" id="upfile1" name="upfile1" size="70" onchange="excuteExcel1()"/></td>
	    </tr>			    		   
		</table>
</odin:groupBox>
<odin:gridSelectColJs name="xb" codeType="AAC004" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="xz" codeType="EAE020" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="dylb" codeType="AKC021" ></odin:gridSelectColJs>
<odin:editgrid property="kl19" title="报销主信息" width="780" height="200" autoFill="false">
	<odin:gridJsonDataModel>
	  <odin:gridDataCol name="zyjsh"/>
	  <odin:gridDataCol name="jsxh"/> 
	  <odin:gridDataCol name="yybm"/>
	  <odin:gridDataCol name="grbh"/> 
	  <odin:gridDataCol name="xm"/>
	  <odin:gridDataCol name="xb"/> 
	  <odin:gridDataCol name="xz"/>
	  <odin:gridDataCol name="dylb"/> 
	  <odin:gridDataCol name="ryrq"/>
	  <odin:gridDataCol name="cyrq"/> 
	  <odin:gridDataCol name="zzjsrq"/>
	  <odin:gridDataCol name="ybnd"/> 
	  <odin:gridDataCol name="zyts"/>
	  <odin:gridDataCol name="cyzdjbmc"/> 
	  <odin:gridDataCol name="ksmc"/>
	  <odin:gridDataCol name="cwh"/> 
	  <odin:gridDataCol name="zfy"/>
	  <odin:gridDataCol name="zlfy"/> 
	  <odin:gridDataCol name="zffy"/>
	  <odin:gridDataCol name="zwzf"/> 
	  <odin:gridDataCol name="qfbz"/>
	  <odin:gridDataCol name="ybfy"/>
	  <odin:gridDataCol name="hjzf"/>
	  <odin:gridDataCol name="tcje"/> 
	  <odin:gridDataCol name="deje"/>
	  <odin:gridDataCol name="bzje"/>
	  <odin:gridDataCol name="lmje"/>
	  <odin:gridDataCol name="zxje"/> 
	  <odin:gridDataCol name="hjbxje"/>
	  <odin:gridDataCol name="grxjzf"/>
	  <odin:gridDataCol name="zyjsxbh"  isLast="true"/> 
	</odin:gridJsonDataModel>
	<odin:gridColumnModel>
  	  <odin:gridRowNumColumn />
	  <odin:gridColumn header="住院结算号" dataIndex="zyjsh" edited="false" width="80"/>
	  <odin:gridColumn header="结算序号" dataIndex="jsxh" edited="false" width="80"/>
	  <odin:gridColumn header="医院编号" dataIndex="yybm" edited="false" width="60"/>
	  <odin:gridColumn header="个人编号" dataIndex="grbh" edited="false" width="60"/>
	  <odin:gridColumn header="姓名" dataIndex="xm" edited="false" width="80"/>
	  <odin:gridColumn header="性别" dataIndex="xb" edited="false"  codeType="AAC004" editor="select" width="50"/>
	  <odin:gridColumn header="险种" dataIndex="xz" edited="false"  codeType="EAE020" editor="select" width="50"/>
	  <odin:gridColumn header="待遇类别" dataIndex="dylb" edited="false"  codeType="AKC021" editor="select"width="60"/>
	  <odin:gridColumn header="入院日期" dataIndex="ryrq" edited="false" width="60"/>
	  <odin:gridColumn header="出院日期" dataIndex="cyrq" edited="false" width="60"/>
	  <odin:gridColumn header="最终结算日期" dataIndex="zzjsrq" edited="false" width="80"/>
	  <odin:gridColumn header="医保年度" dataIndex="ybnd" edited="false" width="60"/>
	  <odin:gridColumn header="住院天数" dataIndex="zyts" edited="false" width="60"/>
	  <odin:gridColumn header="出院诊断疾病名称" dataIndex="cyzdjbmc" edited="false" width="80"/>
	  <odin:gridColumn header="科室名称" dataIndex="ksmc" edited="false" width="60"/>
	  <odin:gridColumn header="病区床位" dataIndex="cwh" edited="false" width="60"/>
	  <odin:gridColumn header="总费用" dataIndex="zfy" edited="false" width="60"/>
	  <odin:gridColumn header="自理费用" dataIndex="zlfy" edited="false" width="60"/>
	  <odin:gridColumn header="自费金额" dataIndex="zffy" edited="false" width="60"/>
	  <odin:gridColumn header="转外自负" dataIndex="zwzf" edited="false" width="60"/>
	  <odin:gridColumn header="起付标准额" dataIndex="qfbz" edited="false" width="60"/>
	  <odin:gridColumn header="医保费用" dataIndex="ybfy" edited="false" width="60"/>
	  <odin:gridColumn header="合计自负" dataIndex="hjzf" edited="false" width="60"/>
	  <odin:gridColumn header="统筹金额" dataIndex="tcje" edited="false" width="60"/>
	  <odin:gridColumn header="大额金额" dataIndex="deje" edited="false" width="60"/>
	  <odin:gridColumn header="补助金额" dataIndex="bzje" edited="false" width="60"/>
	  <odin:gridColumn header="劳模金额" dataIndex="lmje" edited="false" width="60"/>
	  <odin:gridColumn header="专项金额" dataIndex="zxje" edited="false" width="60"/>
	  <odin:gridColumn header="合计报销" dataIndex="hjbxje" edited="false" width="60"/>
	  <odin:gridColumn header="个人现金" dataIndex="grxjzf" edited="false" width="60"/>
	  <odin:gridColumn header="转院介绍信编号" dataIndex="zyjsxbh" edited="false"  width="60" isLast="true"/>
	</odin:gridColumnModel>
	<odin:gridJsonData>
		{
	        data:[]
	    }
	</odin:gridJsonData>		
	</odin:editgrid>	
	
	<odin:groupBox title="盘片导入(盘片格式<住院结算号><结算序号><医保目录ID><医保目录名称><目录类别><发票类别>...)">
		<table border="0" id="yw2" align="center" width="100%"  cellpadding="0" cellspacing="0">
	   	<tr>
	     	<td><input type="file" id="upfile2" name="upfile2" size="70" onchange="excuteExcel2()"/></td>
	    </tr>			    		   
		</table>
	</odin:groupBox>
	
	
	<odin:editgrid property="kl22" title="报销明细" width="780" height="200" autoFill="false">
	<odin:gridJsonDataModel>
	  <odin:gridDataCol name="zyjsh"/>
	  <odin:gridDataCol name="jsxh" /> 
	  <odin:gridDataCol name="yzxh" /> 
	  <odin:gridDataCol name="ybmlid"/>
	  <odin:gridDataCol name="ybmlmc"/> 
	  <odin:gridDataCol name="mllb"/>
	  <odin:gridDataCol name="fpgl"/> 
	  <odin:gridDataCol name="zffl"/>
	  <odin:gridDataCol name="jx"/> 
	  <odin:gridDataCol name="gg"/>
	  <odin:gridDataCol name="dw"/> 
	  <odin:gridDataCol name="dj"/> 
	  <odin:gridDataCol name="ts"/>
	  <odin:gridDataCol name="sl"/> 
	  <odin:gridDataCol name="je"/> 
	  <odin:gridDataCol name="zfbl"/>
	  <odin:gridDataCol name="zfje"/> 
	  <odin:gridDataCol name="rq"/> 
	  <odin:gridDataCol name="bz" isLast="true"/>
	</odin:gridJsonDataModel>
	<odin:gridColumnModel>
  	  <odin:gridRowNumColumn />
      <odin:gridColumn  id="yes" header="住院结算号" dataIndex="zyjsh" edited="false"  width="80"/>
	  <odin:gridColumn header="结算序号" dataIndex="jsxh" edited="false" width="80"/>
	  <odin:gridColumn header="医嘱序号" dataIndex="yzxh" edited="false" width="60"/>
	  <odin:gridColumn header="医保目录ID" dataIndex="ybmlid" edited="false" width="80"/>
	  <odin:gridColumn header="医保目录名称" dataIndex="ybmlmc" edited="false" width="80"/>
	  <odin:gridColumn header="目录类别" dataIndex="mllb" edited="false" width="50"/>
	  <odin:gridColumn header="发票类别" dataIndex="fpgl" edited="false" width="50"/>
	  <odin:gridColumn header="自负分类" dataIndex="zffl" edited="false" width="50"/>
	  <odin:gridColumn header="剂型" dataIndex="jx" edited="false" width="40"/>
	  <odin:gridColumn header="规格" dataIndex="gg" edited="false" width="40"/>
	  <odin:gridColumn header="单位" dataIndex="dw" edited="false" width="40"/>
	  <odin:gridColumn header="标准价格" dataIndex="dj" edited="false" width="50"/>
	  <odin:gridColumn header="帖数" dataIndex="ts" edited="false" width="40"/>
	  <odin:gridColumn header="数量" dataIndex="sl" edited="false" width="40"/>
	  <odin:gridColumn header="金额" dataIndex="je" edited="false" width="50"/>
	  <odin:gridColumn header="自付比例" dataIndex="zfbl" edited="false" width="50"/>
	  <odin:gridColumn header="自付金额" dataIndex="zfje" edited="false" width="50"/>
	  <odin:gridColumn header="日期" dataIndex="rq" edited="false" width="40"/>
      <odin:gridColumn  header="备注" dataIndex="bz" isLast="true" isLast="true"/>
	</odin:gridColumnModel>
	<odin:gridJsonData>
		{
	        data:[]
	    }
	</odin:gridJsonData>		
</odin:editgrid>
</odin:form>
</odin:base>
</body>
</html>

