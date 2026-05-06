<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312" />
<title>工伤生育报销复审</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>
<odin:form action="/com/insigma/siis/local/module/medicalmgmt/injmatverify/SaveAction.do?method=save" method="post">
<script type="text/javascript" src="queryInfoStub.js"></script>
<script type="text/javascript" src="InjMatVerify.js"></script>
<script>
		      function doSave()
			  {
			      alert('按钮单击事件触发！');     
			  }
</script> 
	
<div id="btnToolBarDiv" style="height:0"></div>
<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
	<odin:textForToolBar text=""/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar text="审核通过" handler="save"/>
	<odin:buttonForToolBar isLast="true"  text="审核不通过" handler="update"/>
</odin:toolBar>
<odin:keyMap property="testAddKey">
	<odin:keyMapItem key="Q" alt="true" fn="query" isLast="true"></odin:keyMapItem>
</odin:keyMap>
<table width="98%" >

<tr>
  <td>
     <odin:groupBox title="输入查询条件">
			<table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
			<odin:tabLayOut /> 
			   <tr>
			     <tags:BasicPeopleInfoSimple />
			     <odin:textEdit property="aac003" label="姓名"  size="20"></odin:textEdit>
			     <odin:textEdit property="aae135" label="身份证号码"  size="22"></odin:textEdit>
			   </tr>
			   <tr>
			   	 <odin:hidden property="flag"/>
                 <td colspan="3">
					<table>
						<tr>
							<odin:dateEdit property="ake010_str" label="经办时间段" size="10" onchange="startDate(this)" />
							<td nowrap>—</td>
							<odin:dateEdit property="ake010_end" size="10" onchange="endDate(this)" />
						</tr>		
					</table>
				</td>	     		
                 <td width="330" align="right" colspan="3"><odin:button text="查询(<U>Q</U>)" handler ="query" /></td>
               </tr>		   
			</table>
		</odin:groupBox>
    </td>
</tr>	
</table>

<odin:gridSelectColJs name="aka130" codeType="AKA130"/>
<odin:gridSelectColJs name="akc021" codeType="AKC021"/>
<odin:gridSelectColJs name="ekz030" codeType="EKZ030"/>
<odin:editgrid property="grid1" autoFill="false" title="报销信息" width="768" height="300" rowDbClick="getOpsenoInfo">
	<odin:gridJsonDataModel>
		  <odin:gridDataCol name="check"/>
		  <odin:gridDataCol name="aka130" />  
		  <odin:gridDataCol name="eac001" />
		  <odin:gridDataCol name="aac003" />
		  <odin:gridDataCol name="akc021" />
		  <odin:gridDataCol name="aae044"/>
		  <odin:gridDataCol name="aae030"/>
		  <odin:gridDataCol name="ekz030" />
		  <odin:gridDataCol name="akb081" />
		  <odin:gridDataCol name="ekz027" />
		  <odin:gridDataCol name="elc007" />
		  <odin:gridDataCol name="aae011" />
		  <odin:gridDataCol name="opseno" />
		  <odin:gridDataCol name="aae036" isLast="true"/>
	</odin:gridJsonDataModel>
	<odin:gridColumnModel>
		  <odin:gridColumn header="选择" width="50" dataIndex="check" gridName="grid1" header="selectall" editor="checkbox" edited="true"/>
		  <odin:gridColumn  header="报销类型" codeType="AKA130" editor="select" edited="false" dataIndex="aka130" width="80" />
		  <odin:gridColumn  header="社保编号"  dataIndex="eac001" width="60"/>
		  <odin:gridColumn  header="姓名" dataIndex="aac003" width="60"/>
		  <odin:gridColumn  header="医疗人员类别" codeType="AKC021" editor="select" edited="false" dataIndex="akc021" width="80" />
		  <odin:gridColumn  header="就诊医院"  dataIndex="aae044" width="100"/>
		  <odin:gridColumn  header="开始时间"  dataIndex="aae030" width="60"/>
		  <odin:gridColumn  header="诊断类型" codeType="EKZ030" editor="select" edited="false" dataIndex="ekz030" width="60" />
		  <odin:gridColumn  header="总费用"  dataIndex="akb081" width="80"/>
		  <odin:gridColumn hidden="true" header="工伤生育结算ID"  dataIndex="ekz027"/>
		  <odin:gridColumn  header="报销金额"  dataIndex="elc007" width="80"/>
		  <odin:gridColumn  header="经办人"  dataIndex="aae011" width="80"/>
		  <odin:gridColumn  hidden="true" header="日志ID" dataIndex="opseno"/>
		  <odin:gridColumn  header="经办时间"  dataIndex="aae036" width="80" isLast="true"/>
	  </odin:gridColumnModel>
	<odin:gridJsonData>
	        {
			    data:[]
			}	
	</odin:gridJsonData>		
</odin:editgrid>
</odin:form>
<script>
	Ext.onReady(function(){	
		var date=new Date();
		var mm=date.getMonth()+1;mm=(mm <10?"0"+mm:mm);
		var dd=date.getDate();dd=(dd <10?"0"+dd:dd);
		var sysdate=date.getFullYear()+"-"+mm+"-"+dd;		
		 document.all.ake010_str.value=sysdate;
		 document.all.ake010_end.value=sysdate;
	});
</script>
</odin:base>
</body>
</html>

