<%@ page language="java" contentType="text/html; charset=GBK" pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%
	String ctxpath = request.getContextPath();
%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>定点医疗机构</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
<odin:window src="/sys/excel/simpleExpExcelWindow.jsp" title="导出数据" id="simpleExpWin" height="160"></odin:window>

<script type="text/javascript" src="medOrgMgmt.js"></script>
<script type="text/javascript" src="queryStub.js"></script>
<script type="text/javascript" src="queryKf04Stub.js"></script>
</head>
<body>
<odin:base>

<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:fill/>
	
	<odin:buttonForToolBar  isLast="true" text="新增(<U>N</U>)"  handler="doNew" iconCls="iconToolBarBtnAdd"/>	
<!--	<odin:buttonForToolBar  text="停用(<U>S</U>)" handler="doStop" iconCls="iconToolBarBtnRemove"/>-->
<!--	<odin:buttonForToolBar isLast="true"  text="启用(<U>S</U>)" handler="doOpen" iconCls="iconToolBarBtnSave"/>-->
</odin:toolBar>
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<br>
<br>

<odin:groupBox title="请输入查询条件">
<table border="0" id="myform" align="center" width="100%"  cellpadding="0" cellspacing="0">
<odin:tabLayOut />
	<tr> 
		<odin:textEdit property="akb020" label="定点机构编码"/>   
	 	<odin:textEdit property="aae044" label="定点机构名称" />
	 	<odin:select property="ekf005s" label="主从关系" data="['1','主医疗机构'],['2','从医疗机构']" disabled="false" ></odin:select>  
	</tr>
   	<tr>
	 	<odin:select property="akb023" codeType="akb023" label="定点机构类别" disabled="false" ></odin:select>  
	 	<odin:select property="akb022" codeType="akb022" label="定点机构类型" disabled="false" ></odin:select>
	 	<odin:select property="aka101" codeType="aka101" label="医院等级" disabled="false" ></odin:select>  
   	</tr>
   	<tr>
	 	<odin:select property="akb024" codeType="akb024" label="医院性质" disabled="false" ></odin:select>
   	 	<odin:select property="akb025" codeType="AKB025" label="总额预付" disabled="false" ></odin:select>
   	 	<odin:select property="akb026" codeType="AKB026" label="是否营利" disabled="false" ></odin:select>
   	</tr>
   	<tr>
   	 	<odin:select property="ekf004" codeType="ekf004" label="管理员" disabled="false" ></odin:select>
	 	<odin:select property="aae100" codeType="aae100" label="状态"   ></odin:select>  
    	<td align="right" colspan="2"><odin:button text="查 询(<U>Q</U>)" handler ="findMedOrg" /></td>
	</tr>
</table>
</odin:groupBox> 

<table width="100%">
<tr>
<td width="800" align="left">
<odin:form action="/com/insigma/siis/local/module/medicalmgmt/medorgmgmt/StopMedAction.java?method=stopMed">
<odin:hidden property="flag"/>
<odin:gridSelectColJs name="aka101" codeType="AKA101"></odin:gridSelectColJs>
<odin:gridSelectColJs name="akb023" codeType="AKB023"></odin:gridSelectColJs>
<odin:gridSelectColJs name="akb024" codeType="AKB024"></odin:gridSelectColJs>
<odin:gridSelectColJs name="akb025" codeType="AKB025"></odin:gridSelectColJs>
<odin:gridSelectColJs name="akb026" codeType="AKB026"></odin:gridSelectColJs>
<odin:gridSelectColJs name="akb028" codeType="AKB028"></odin:gridSelectColJs>
<odin:gridSelectColJs name="aae100" codeType="aae100"></odin:gridSelectColJs>
<odin:gridSelectColJs name="ekf004" codeType="ekf004"></odin:gridSelectColJs>
<odin:gridSelectColJs name="akb022" codeType="AKB022"></odin:gridSelectColJs>
<odin:gridSelectColJs name="aaa162" codeType="AAA162"></odin:gridSelectColJs>
<odin:hidden property="grid1Data"/>
	<odin:toolBar property="myToolBar1">
		<odin:fill></odin:fill>
		<odin:buttonForToolBar text="导出EXCEL" handler="expPersonInfo" isLast="true"  ></odin:buttonForToolBar> 
	</odin:toolBar>

<odin:gridWithPagingTool property="grid1" autoFill="false" title="查询结果" pageSize="100" topToolBar="myToolBar1"
      url="/common/pageQueryAction.do?method=query" width="780" height="400" isFirstLoadData="true" rowDbClick="doDbClick">
<odin:gridJsonDataModel >
  <odin:gridDataCol name="check" />
  <odin:gridDataCol name="aaz107" />
  <odin:gridDataCol name="akb020" />
  <odin:gridDataCol name="aae044" />
  <odin:gridDataCol name="ekf005" />
  <odin:gridDataCol name="aae044_1" />
  <odin:gridDataCol name="aka101" />
  <odin:gridDataCol name="akb029" />
  <odin:gridDataCol name="akb023" />
  <odin:gridDataCol name="akb022" />
  <odin:gridDataCol name="akb024" />
  <odin:gridDataCol name="aaa162" />
  <odin:gridDataCol name="aae004" />
  <odin:gridDataCol name="aae005" />
  <odin:gridDataCol name="aae006" />
  <odin:gridDataCol name="ake514" />
  <odin:gridDataCol name="akf003" />
  <odin:gridDataCol name="ekf010" />		
  <odin:gridDataCol name="aae030" />	
  <odin:gridDataCol name="aae031"/>
  <odin:gridDataCol name="akb025" />
  <odin:gridDataCol name="akb026" />
  <odin:gridDataCol name="akb027" />
  <odin:gridDataCol name="akb028" />
  <odin:gridDataCol name="akb030" />
  <odin:gridDataCol name="akb031" />
  <odin:gridDataCol name="aae013" />
  <odin:gridDataCol name="aaa027" />		
  <odin:gridDataCol name="aae159" />	
  <odin:gridDataCol name="aae100" />
  <odin:gridDataCol name="aae011" />
   <odin:gridDataCol name="ekf004" />
   <odin:gridDataCol name="gaa001" />
   <odin:gridDataCol name="akb0291" />
  <odin:gridDataCol name="aae007"   isLast="true" />
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  <odin:gridRowNumColumn />
  <odin:gridColumn  header="selectall" dataIndex="check" gridName="grid1" editor="checkbox"  edited="true"/>
  <odin:gridColumn  header="定点ID" dataIndex="aaz107" hidden="true" width="80"/>
  <odin:gridColumn  header="管理员" dataIndex="ekf004" codeType="EKF004" editor="select"  width="50"/>
  <odin:gridColumn  header="类号" dataIndex="akb030" width="50"/>
  <odin:gridColumn  header="尾号" dataIndex="akb031" width="50"/>
  <odin:gridColumn  header="定点机构编码" dataIndex="akb020" width="90"/>
  <odin:gridColumn  header="定点机构名称" dataIndex="aae044" width="200"/>
  <odin:gridColumn  header="主机构编码" dataIndex="ekf005" width="90"/>
  <odin:gridColumn  header="主机构名称" dataIndex="aae044_1" width="200"/>
  <odin:gridColumn  header="等级" dataIndex="aka101" codeType="AKA101" editor="select" width="80"/>
  <odin:gridColumn  header="排序序号" dataIndex="akb029" width="60"/>
  <odin:gridColumn  header="类别" dataIndex="akb023" codeType="AKB023" editor="select" width="80"/>
  <odin:gridColumn  header="定点机构类型" dataIndex="akb022" codeType="AKB022" editor="select" width="100"/>
  <odin:gridColumn  header="医院性质" dataIndex="akb024" codeType="AKB024" editor="select" width="100"/>
  <odin:gridColumn  header="协议状态" dataIndex="aaa162"     codeType="AAA162" editor="select"  width="60"/>  
  <odin:gridColumn  header="状态" dataIndex="aae100" codeType="aae100" editor="select"   width="60"/>
  <odin:gridColumn  header="开始时间" dataIndex="aae030" width="100"/>
  <odin:gridColumn  header="结束时间" dataIndex="aae031" width="100"/>
  <odin:gridColumn  header="总额预付" dataIndex="akb025" codeType="AKB025" editor="select" width="100"/>
  <odin:gridColumn  header="是否盈利" dataIndex="akb026" codeType="AKB026" editor="select" width="100"/>
  <odin:gridColumn  header="铜牌号" dataIndex="akb027" width="100"/>
  <odin:gridColumn  header="是否可下载" dataIndex="akb028" codeType="AKB028" editor="select" width="100"/>
  <odin:gridColumn  header="备注" dataIndex="aae013" width="100"/>
  <odin:gridColumn  header="IP地址" dataIndex="akf003" width="100"/>
  <odin:gridColumn  header="分配服务器地址" dataIndex="ekf010" width="160"/>   
  <odin:gridColumn  header="信息科联系人" dataIndex="aae004" width="80"/>
  <odin:gridColumn  header="联系方式" dataIndex="aae005" width="60"/>
  <odin:gridColumn  header="统筹区编码" dataIndex="aaa027" hidden="true"/>   
  <odin:gridColumn  header="联系电子邮箱" dataIndex="aae159" hidden="true"/>
  <odin:gridColumn  header="地址" dataIndex="aae006" width="100"/>
  <odin:gridColumn  header="邮政编码" dataIndex="aae007"  width="80" />
  <odin:gridColumn  header="床位数" dataIndex="ake514" width="60"  />  
  <odin:gridColumn  header="国家编码" dataIndex="gaa001" width="60"  /> 
  <odin:gridColumn  header="主医疗机构序号" dataIndex="akb0291" hidden="true"/>
  <odin:gridColumn  header="经办人" dataIndex="aae011" width="80"  isLast="true" />  
 
  
</odin:gridColumnModel>	
<odin:gridJsonData>
	{data:[]}
</odin:gridJsonData>		
</odin:gridWithPagingTool>
</odin:form>
</td>
</tr>
</table>
</odin:base>
</body>
</html>

