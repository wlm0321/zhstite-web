<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>Insert title here</title>
<odin:head/>
<odin:MDParam></odin:MDParam>

</head>
<body >
<odin:base>
<script type="text/javascript" src="PhotoMaintenance.js"></script>
<script type="text/javascript" src="findPersonPhotoInfoFromCzrkxpStub.js"></script>
<script type="text/javascript" src="findPersonPhotoInfoStub.js"></script>
<tags:ShortcutKey/>
<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar text="清屏(<u>C</u>)"  handler="clear" iconCls="iconToolBarBtnClearall"/>	
	<odin:buttonForToolBar isLast="true" text="保存(<u>S</u>)"  handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>
<table>
		<tr>
			<td height="26" >&nbsp;</td>
		</tr>
</table>
<tags:BasicEmpInfo onPersonSelected="findPhoto" onPersonCleared="" />
<odin:form action="/com/insigma/siis/local/module/cardmgmt/photomaintenance/SaveAction.do?method=save" method="post">
<odin:groupBox title="照片信息">
	<table border="0"  align="center" width="100%"  cellpadding="0" cellspacing="0">		   
	   <tr align="center">
           <td>
              <table>
               <tr><td><img  id="pic1"  width="80" alt="无照片"  height="99"/></td></tr>
               <tr align="center"><td><input type="checkbox" name="check1" readonly="readonly" onclick="changeCheck1()"/></td>
               <td><label id="id1" ></label></td></tr>
              </table>
           </td>
           <td>
              <table>
               <tr><td><img  id="pic2"  width="80" alt="无照片"  height="99"/></td></tr>
               <tr align="center"><td><input type="checkbox" name="check2" readonly="readonly" onclick="changeCheck2()"/></td>
               <td><label id="id2" ></label></td></tr>
              </table>
           </td>
           <td>
              <table>
               <tr><td><img  id="pic3"  width="80" alt="无照片"  height="99"/></td></tr>
               <tr align="center"><td><input type="checkbox" name="check3" readonly="readonly" onclick="changeCheck3()"/></td>
               <td><label id="id3" ></label></td></tr>
              </table>
           </td>
           <td>
              <table>
               <tr><td><img  id="pic4"  width="80" alt="无照片"  height="99"/></td></tr>
               <tr align="center"><td><input type="checkbox" name="check4"  readonly="readonly" onclick="changeCheck4()"/></td>
               <td><label id="id4" ></label></td></tr>
              </table>
           </td>
           <td>
              <table>
               <tr><td><img  id="pic5"  width="80" alt="无照片"  height="99"/></td></tr>
               <tr align="center"><td><input type="checkbox" name="check5" readonly="readonly" onclick="changeCheck5()"/></td>
               <td><label id="id5" ></label></td></tr>
              </table>
           </td>                               
	   </tr>
    </table>	
</odin:groupBox>

<odin:gridSelectColJs name="czrk2dxpbj" codeType="CZRK2DXPBJ" ></odin:gridSelectColJs>
<odin:editgrid property="photoinfo" width="784" height="180" title="照片列表" autoFill="false">
<odin:gridJsonDataModel>
      <odin:gridDataCol name="check"/>
	  <odin:gridDataCol name="czrkxpid"/> 
	  <odin:gridDataCol name="czrkxxtqsj"/> 
	  <odin:gridDataCol name="czrk2dxpbj"/> 
	  <odin:gridDataCol name="picturehref" isLast="true"/>
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  	  <odin:gridColumn  header="选择"  width="50" dataIndex="check" editor="checkbox" edited="false"/>
	  <odin:gridColumn  header="照片ID" width="80" dataIndex="czrkxpid" width="100" />
	  <odin:gridColumn  header="照片采集时间" dataIndex="czrkxxtqsj" width="120" />
	  <odin:gridColumn  header="图片标记" dataIndex="czrk2dxpbj" codeType="CZRK2DXPBJ" editor="select" edited="false" width="140"/>
	  <odin:gridColumn  header="图片链接" dataIndex="picturehref" width="80"  isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>		
</odin:editgrid>
<odin:hidden property="photonum"/>
<odin:hidden property="deletenum"/>
<odin:hidden property="aac001"/>
</odin:form>
</odin:base>
</body>
</html>

