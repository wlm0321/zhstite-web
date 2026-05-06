<%@ page language="java" contentType="text/html; charset=GBK"
	pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>国家药品目录编码导入</title>
<odin:head />
<tags:BasicExcelReadAndExp />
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
	<script type="text/javascript" src="checkStub.js"></script>
	<script type="text/javascript" src="nationaldrugsImport.js"></script>
	<script type="text/javascript"
		src="<%=request.getContextPath()%>/pages/common/readexcel.js"></script>
	<script type="text/javascript"
		src="<%=request.getContextPath()%>/pages/organizationmgmt/common/common.js"></script>
	<table>
		<tr>
			<td height="26">&nbsp;</td>
		</tr>
	</table>
	<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
	<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
		<odin:textForToolBar text="业务输入区" />
		<odin:fill />
		<odin:opLogButtonForToolBar />
		<odin:buttonForToolBar text="清屏(<u>C</u>)" handler="clear"
			iconCls="iconToolBarBtnClearall" />
		<odin:buttonForToolBar text="盘片导入(<u>X</u>)" handler="excuteExcel" />
		<odin:buttonForToolBar isLast="true" text="保存(<u>S</u>)"
			handler="save" iconCls="iconToolBarBtnSave" />
	</odin:toolBar>
	<odin:keyMap property="testAddKey2">
		<odin:keyMapItem key="X" alt="true" fn="excuteExcel" isLast="true"></odin:keyMapItem>
	</odin:keyMap>
	<odin:form action="/com/insigma/siis/local/module/codingstandard/nationaldrugsimport/SaveAction.do?method=save"
		method="post">
		<odin:hidden property="grid1Data" />
		<table width="100%">
			<tr valign="top">
				<td><odin:groupBox title="盘片导入">
					<table border="0" id="yw2" align="center" width="100%"
						cellpadding="0" cellspacing="0">
						<tr>
							<td><odin:panel title="盘片格式和代码查询" property="panel0"
								contentEl="div0" collapsible="true" collapsed="false"
								frame="true" /></td>
						</tr>
						<tr>
							<td><label id="fileTitle"
								style="font-size: 12px; color: black;"><b>文件路径:</b></label> <input
								type="file" id="upfile" name="upfile" size="70"
								onchange="excuteExcel()" /></td>
						</tr>
					</table>
				</odin:groupBox></td>
			</tr>

			<div id="div0"><label id="ppgs1"
				style="font-size: 12px; color: blue;"><b></b><br>
			</label> <label id="ppgs11" style="font-size: 12px; color: blue;">&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;<br>
			<br>
			</label></div>
		</table>

		<odin:tab id="tab" width="100%" height="500" width="780" tabchange="beforeTabChange">
			<odin:tabModel>
				<odin:tabItem title="导入列表" id="tab1"></odin:tabItem>
				<odin:tabItem title="导入错误列表" id="tab2" isLast="true"></odin:tabItem>
			</odin:tabModel>

			<odin:tabCont itemIndex="tab1">
				<odin:editgrid property="list" topBarId="myToolBar1" title="导入列表"
					width="780" height="350" autoFill="false">
				<odin:gridJsonDataModel>
				 <odin:gridDataCol name="check" />
				 <odin:gridDataCol name="gam022" />
                 <odin:gridDataCol name="gam001" />
                 <odin:gridDataCol name="gam002" />
                 <odin:gridDataCol name="gam003" />
                 <odin:gridDataCol name="gam004" />
                 <odin:gridDataCol name="gam005" />
                 <odin:gridDataCol name="gam006" />
                 <odin:gridDataCol name="gam007" />
                 <odin:gridDataCol name="gam008" />
                 <odin:gridDataCol name="gam009" />
                 <odin:gridDataCol name="gam010" />
                 <odin:gridDataCol name="gam011" />
                 <odin:gridDataCol name="gam012" />
                 <odin:gridDataCol name="gam013" />
                 <odin:gridDataCol name="gam014" />
                 <odin:gridDataCol name="gam015" />
                 <odin:gridDataCol name="gam016" />
                 <odin:gridDataCol name="gam017" />
                 <odin:gridDataCol name="gam018" />
                 <odin:gridDataCol name="gam019" />
                 <odin:gridDataCol name="gam020" />
                 <odin:gridDataCol name="gam021" isLast="ture"/>
                </odin:gridJsonDataModel>
				<odin:gridColumnModel>
                  <odin:gridRowNumColumn />
                  <odin:gridColumn header="selectall" dataIndex="check" editor="checkbox" width="30" edited="false" hidden="true" />
                  <odin:gridColumn header="数据来源" dataIndex="gam022" width="80" editor="text" edited="false" />
                  <odin:gridColumn header="药品代码" dataIndex="gam001" width="80" editor="text" edited="false" />
                  <odin:gridColumn header="注册名称" dataIndex="gam002" width="80" editor="text" edited="false" />
                  <odin:gridColumn header="商品名称" dataIndex="gam003" width="80" editor="text" edited="false" />
                  <odin:gridColumn header="注册剂型" dataIndex="gam004" width="80" editor="text" edited="false" />
                  <odin:gridColumn header="实际剂型" dataIndex="gam005" width="80" editor="text" edited="false" />
                  <odin:gridColumn header="注册规格" dataIndex="gam006" width="80" editor="text" edited="false" />
                  <odin:gridColumn header="实际规格" dataIndex="gam007" width="80" editor="text" edited="false" />
                  <odin:gridColumn header="包装材质" dataIndex="gam008" width="80" editor="text" edited="false" />
                  <odin:gridColumn header="最小包装数量" dataIndex="gam009" width="80" editor="text" edited="false" />
                  <odin:gridColumn header="最小制剂单位" dataIndex="gam010" width="80" editor="text" edited="false" />
                  <odin:gridColumn header="最小包装单位" dataIndex="gam011" width="80" editor="text" edited="false" />
                  <odin:gridColumn header="药品企业" dataIndex="gam012" width="80" editor="text" edited="false" />
                  <odin:gridColumn header="批准文号" dataIndex="gam013" width="80" editor="text" edited="false" />
                  <odin:gridColumn header="药品本位码" dataIndex="gam014" width="80" editor="text" edited="false" />
                  <odin:gridColumn header="市场状态" dataIndex="gam015" width="80" editor="text" edited="false" />
                  <odin:gridColumn header="分包装企业" dataIndex="gam016" width="80" editor="text" edited="false" />
                  <odin:gridColumn header="医保药品名称" dataIndex="gam017" width="80" editor="text" edited="false" />
                  <odin:gridColumn header="2020版甲乙类" dataIndex="gam018" width="80" editor="text" edited="false" />
                  <odin:gridColumn header="医保剂型" dataIndex="gam019" width="80" editor="text" edited="false" />
                  <odin:gridColumn header="编号" dataIndex="gam020" width="80" editor="text" edited="false" />
                  <odin:gridColumn header="备注" dataIndex="gam021" width="80" editor="text" edited="false" isLast="ture" />
           </odin:gridColumnModel>
          <odin:gridJsonData>
	        {
              data:[]       
             }
         </odin:gridJsonData>
		 </odin:editgrid>
	   </odin:tabCont>
			
         <odin:tabCont itemIndex="tab2">
				<odin:toolBar property="myToolBar1">
					<odin:separator />
					<odin:fill></odin:fill>
					<odin:separator />
					<odin:buttonForToolBar text="导出EXCEL" handler="expExcelData" isLast="true"></odin:buttonForToolBar>
				</odin:toolBar>
				<odin:editgrid property="list1" topBarId="myToolBar1" width="780"
					height="350" autoFill="false">
					<odin:gridJsonDataModel>
					 <odin:gridDataCol name="error" />
					 <odin:gridDataCol name="gam022" />
                     <odin:gridDataCol name="gam001" />
                     <odin:gridDataCol name="gam002" />
                     <odin:gridDataCol name="gam003" />
                     <odin:gridDataCol name="gam004" />
                     <odin:gridDataCol name="gam005" />
                     <odin:gridDataCol name="gam006" />
                     <odin:gridDataCol name="gam007" />
                     <odin:gridDataCol name="gam008" />
                     <odin:gridDataCol name="gam009" />
                     <odin:gridDataCol name="gam010" />
                     <odin:gridDataCol name="gam011" />
                     <odin:gridDataCol name="gam012" />
                     <odin:gridDataCol name="gam013" />
                     <odin:gridDataCol name="gam014" />
                     <odin:gridDataCol name="gam015" />
                     <odin:gridDataCol name="gam016" />
                     <odin:gridDataCol name="gam017" />
                     <odin:gridDataCol name="gam018" />
                     <odin:gridDataCol name="gam019" />
                     <odin:gridDataCol name="gam020" />
                     <odin:gridDataCol name="gam021" isLast="ture" />
                  </odin:gridJsonDataModel>
					
			     <odin:gridColumnModel>
                  <odin:gridRowNumColumn />
                  <odin:gridColumn header="错误信息" dataIndex="error" width="250" editor="text" edited="false" />
                  <odin:gridColumn header="数据来源" dataIndex="gam022" width="80" editor="text" edited="false" />
                  <odin:gridColumn header="药品代码" dataIndex="gam001" width="80" editor="text" edited="false" />
                  <odin:gridColumn header="注册名称" dataIndex="gam002" width="80" editor="text" edited="false" />
                  <odin:gridColumn header="商品名称" dataIndex="gam003" width="80" editor="text" edited="false" />
                  <odin:gridColumn header="注册剂型" dataIndex="gam004" width="80" editor="text" edited="false" />
                  <odin:gridColumn header="实际剂型" dataIndex="gam005" width="80" editor="text" edited="false" />
                  <odin:gridColumn header="注册规格" dataIndex="gam006" width="80" editor="text" edited="false" />
                  <odin:gridColumn header="实际规格" dataIndex="gam007" width="80" editor="text" edited="false" />
                  <odin:gridColumn header="包装材质" dataIndex="gam008" width="80" editor="text" edited="false" />
                  <odin:gridColumn header="最小包装数量" dataIndex="gam009" width="80" editor="text" edited="false" />
                  <odin:gridColumn header="最小制剂单位" dataIndex="gam010" width="80" editor="text" edited="false" />
                  <odin:gridColumn header="最小包装单位" dataIndex="gam011" width="80" editor="text" edited="false" />
                  <odin:gridColumn header="药品企业" dataIndex="gam012" width="80" editor="text" edited="false" />
                  <odin:gridColumn header="批准文号" dataIndex="gam013" width="80" editor="text" edited="false" />
                  <odin:gridColumn header="药品本位码" dataIndex="gam014" width="80" editor="text" edited="false" />
                  <odin:gridColumn header="市场状态" dataIndex="gam015" width="80" editor="text" edited="false" />
                  <odin:gridColumn header="分包装企业" dataIndex="gam016" width="80" editor="text" edited="false" />
                  <odin:gridColumn header="医保药品名称" dataIndex="gam017" width="80" editor="text" edited="false" />
                  <odin:gridColumn header="2020版甲乙类" dataIndex="gam018" width="80" editor="text" edited="false" />
                  <odin:gridColumn header="医保剂型" dataIndex="gam019" width="80" editor="text" edited="false" />
                  <odin:gridColumn header="编号" dataIndex="gam020" width="80" editor="text" edited="false" />
                  <odin:gridColumn header="备注" dataIndex="gam021" width="80" editor="text" edited="false" isLast="ture" />
             </odin:gridColumnModel>
					
            <odin:gridJsonData>
	          {
                  data:[]       
              }
            </odin:gridJsonData>
		</odin:editgrid>
	</odin:tabCont>
		</odin:tab>
		<iframe id="downloadURL" height="0" width="0" src=""></iframe>
	</odin:form>
	
</odin:base>
</body>
</html>
<tags:SysParam />
<tags:SysCalControl />

