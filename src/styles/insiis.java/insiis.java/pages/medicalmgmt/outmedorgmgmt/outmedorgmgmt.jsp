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
<script type="text/javascript" src="getImeStub.js"></script>
<script type="text/javascript" src="outmedorgmgmt.js"></script>
<script type="text/javascript" src="queryStub.js"></script>
<script type="text/javascript" src="queryKf04Stub.js"></script>
</head>
<body>
<odin:base>
<odin:window src="/sys/excel/simpleExpExcelWindow.jsp" title="导出数据" id="simpleExpWin" height="160"></odin:window>

<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:fill/>
	
	<odin:buttonForToolBar  text="修改"  handler="doModify1"  />	
	<odin:buttonForToolBar  text="新增(<U>N</U>)"  handler="doNew" iconCls="iconToolBarBtnAdd"/>	
	<odin:buttonForToolBar isLast="true"  text="停用(<U>S</U>)" handler="doStop" iconCls="iconToolBarBtnRemove"/>
</odin:toolBar>
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<br>
<br>   

<odin:groupBox title="请输入查询条件">
<table border="0" id="myform" align="center" width="100%"  cellpadding="0" cellspacing="0">
<odin:tabLayOut />
   <tr>
     <odin:textEdit property="akb020" label="医疗服务机构编号" size="24"/>   
	 <odin:textEdit property="aae044" label="医疗机构名称" size="24" />
	 <odin:select property="aka101" codeType="aka101" label="等级" size="21"  />
   </tr>
   <tr>
     <odin:select property="akb023" codeType="akb023" label="类别" disabled="false" colspan="2" size="21" ></odin:select>  
	 <odin:select property="akb022" codeType="akb022" label="定点机构类型" disabled="false" size="21" ></odin:select>
 	 <odin:select property="aae100" codeType="AAE100" label="状态" size="21" value="1" colspan="2"/>  
   </tr>
     <odin:select property="eae055" codeType="EAE055" label="省" size="21" onchange="eae055Change"/>
     <odin:select property="aaa170" codeType="EAE056" label="市" size="21" colspan="2"/>  
	 <td></td>
     <td align="right"><odin:button text="查 询(<U>Q</U>)" handler ="findMedOrg" /></td>
</table>
</odin:groupBox> 
 
<table width="100%">
<tr>
<td width="800" align="left">
<odin:form action="/com/insigma/siis/local/module/medicalmgmt/outmedorgmgmt/SaveAction.do?method=save">
<odin:hidden property="flag" />
<odin:gridSelectColJs name="aka101" codeType="AKA101"></odin:gridSelectColJs>
<odin:gridSelectColJs name="akb023" codeType="AKB023"></odin:gridSelectColJs>
 <odin:gridSelectColJs name="aae100" codeType="aae100"></odin:gridSelectColJs>
<odin:gridSelectColJs name="akb022" codeType="AKB022"></odin:gridSelectColJs>
<odin:gridSelectColJs name="aaa162" codeType="AAA162"></odin:gridSelectColJs>
<odin:hidden property="grid1Data"/>
<odin:hidden property="flag"/>
	<odin:toolBar property="myToolBar1">
	<odin:fill></odin:fill>
	<odin:buttonForToolBar text="导出EXCEL" handler="expPersonInfo"   isLast="true"  ></odin:buttonForToolBar> 						        
	</odin:toolBar>
<odin:gridWithPagingTool property="grid1" autoFill="false" title="查询结果" pageSize="100"  topToolBar="myToolBar1"
      url="/common/pageQueryAction.do?method=query" width="780" height="400" isFirstLoadData="true" rowDbClick="doDbClick">
<odin:gridJsonDataModel >
  	<odin:gridDataCol name="check" />
  	<odin:gridDataCol name="aaz107" />
  	<odin:gridDataCol name="akb020" />
  	<odin:gridDataCol name="aae044" />
  	<odin:gridDataCol name="aka101" />
  	<odin:gridDataCol name="akb023" />
  	<odin:gridDataCol name="akb022" />
  	<odin:gridDataCol name="aaa162" />
  	<odin:gridDataCol name="aae004" />
  	<odin:gridDataCol name="aae005" />
	<odin:gridDataCol name="aae100" />
  	<odin:gridDataCol name="aae006" />
   	<odin:gridDataCol name="aka020" />
    <odin:gridDataCol name="aka021" />
  	<odin:gridDataCol name="ake514" />
  	<odin:gridDataCol name="akf003" />
  	<odin:gridDataCol name="ekf010" />		
  	<odin:gridDataCol name="aae030" />	
  	<odin:gridDataCol name="aae031" />
  	<odin:gridDataCol name="aaa0271" />	
  	<odin:gridDataCol name="aaa027" />		
  	<odin:gridDataCol name="aae159" />	
   	<odin:gridDataCol name="aae011" />	
  	<odin:gridDataCol name="aae007" isLast="true" />
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  <odin:gridRowNumColumn />
  <odin:gridColumn  header="selectall" dataIndex="check" gridName="grid1" editor="checkbox"  edited="true"/>
  <odin:gridColumn  header="定点ID" dataIndex="aaz107" hidden="true" width="80"/>
  <odin:gridColumn  header="定点机构编码" dataIndex="akb020" width="90"/>
  <odin:gridColumn  header="定点机构名称" dataIndex="aae044" width="320"/>
  <odin:gridColumn  header="等级" dataIndex="aka101" codeType="AKA101" editor="select" width="80"/>
  <odin:gridColumn  header="类别" dataIndex="akb023" codeType="AKB023" editor="select" width="80"/>
  <odin:gridColumn  header="状态" dataIndex="aae100" codeType="aae100" editor="select"    width="60"/>
  <odin:gridColumn  header="市" dataIndex="aaa0271"  width="100"/>  
  <odin:gridColumn  header="统筹区" dataIndex="aaa027"  width="100"/>   
  <odin:gridColumn  header="拼音简码" dataIndex="aka020" width="100"/>
  <odin:gridColumn  header="五笔简码" dataIndex="aka021" width="100"/>
  <odin:gridColumn  header="联系方式" dataIndex="aae005" width="100"/>
  <odin:gridColumn  header="地址" dataIndex="aae006" width="140"/>
  
  <odin:gridColumn  header="服务机构类型" dataIndex="akb022" hidden="true" codeType="AKB022" editor="select" width="80"/>
  <odin:gridColumn  header="协议状态" dataIndex="aaa162"  hidden="true"   codeType="AAA162" editor="select"  width="60"/>  
  <odin:gridColumn  header="信息科联系人" dataIndex="aae004" hidden="true" width="80"/>
 
  <odin:gridColumn  header="床位数" dataIndex="ake514"  hidden="true" width="60"/>
  <odin:gridColumn  header="IP地址" dataIndex="akf003"  hidden="true" width="100"/>
  <odin:gridColumn  header="分配服务器地址" dataIndex="ekf010"  hidden="true" width="100"/>   
  <odin:gridColumn  header="申请开始日期" dataIndex="aae030" hidden="true" width="100"/>
  <odin:gridColumn  header="结束日期" dataIndex="aae031" hidden="true" width="100"/>
  
  <odin:gridColumn  header="联系电子邮箱" dataIndex="aae159" hidden="true"/>
  <odin:gridColumn  header="邮政编码" dataIndex="aae007"   width="100" />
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
<script>
	Ext.onReady(function(){
		var a = window.dialogArguments;
		if(a==''||a==null){
			if(MDParam.param1=='1'){
				var str="aaa102 not in ('1','5','6','9','10')";
	   			//odin.loadDataForSelectStore('akb022','AKB022',null,str,true);
			}
			else{
				var str="aaa102 not in ('1','5','6','9','10')";
	   			odin.loadDataForSelectStore('akb022','AKB022',null,str,true);
			}
		}
	});
</script>
</body>
</html>

