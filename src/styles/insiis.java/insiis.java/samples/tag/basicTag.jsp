<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>    
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>Insert title here</title>
<odin:head/>
</head>
<body>
<odin:base>
<script>
function doSave(record,index)
{
	alert(index);
	alert('按钮单击事件触发！');     
}
function validateFun()
{
	return false;    
}
<odin:template name="resultTpl">
	'<tpl for="."><div class="x-combo-list-item">{key}&nbsp;&nbsp;&nbsp;&nbsp;{value}</div></tpl>'
</odin:template> 
</script>
<table width="750" align="center">
<!--COLGROUP><COL width='16%'><COL width='17%'><COL width='16%'><COL width='17%'><COL width='16%'><COL width='17%'></COLGROUP-->
<!--tr>
   <td nowrap="nowrap">单位编码</td>
    <odin:textEdit property="aab001"></odin:textEdit> 
   <td nowrap="nowrap">单位编码</td>
      <odin:textEdit property="aab002"></odin:textEdit>
   <td nowrap="nowrap">单位编码</td>
      <odin:textEdit property="aab003"></odin:textEdit>
 </tr-->
 <tr>
   <odin:textEdit  property="aab004" label="单位名称"    inputType="password" readonly="false"></odin:textEdit>
   <odin:select property="aab005"  label="单位名称" value="21" disabled="false" onchange="doSave" data="['11', '身份证'],['21', '毕业证'],['31', '军官正'],['41', '其他证件']"></odin:select>
   <odin:textEdit property="aab006" selectOnFocus="true" validator="validateFun" invalidText="123,错了！" required="true" label="单位名称"></odin:textEdit>
 </tr>
  <tr>
   <odin:dateEdit required="true" value="2008-02-19"   property="aab007" onchange="doSave()" label="单位名称1"></odin:dateEdit>
   <odin:textEdit property="aab008" size="" validator="validateFun" invalidText="123,错了！" label="单位名称" mask="email" colspan="4"></odin:textEdit>
 </tr>
  <tr>
   <odin:select property="aab009" displayField="key" minChars="1" pageSize="3" url="/samples/tag/selectData.jsp" editor="true" tpl="odin.showSelectCodeFtl"  required="true" label="单位名称">
['11', '身份证'],['21', '毕业证'],['31', '军官正'],['41', '其他证件']
   </odin:select>
<odin:numberEdit property="aab010" required="true" decimalPrecision="2" label="单位名称"></odin:numberEdit>
 </tr>
 <tr>
   <odin:textarea property="aab011" label="单位名称" value="var data = Ext.getCmp('grid1').store.data;
   alert(data.itemAt(0).get('company'));
   alert(data.itemAt(0).get('price'));
   alert(data.itemAt(0).get('change'));
   alert(data.itemAt(0).get('lastChange'));
   alert(data.length);

alert(Ext.getCmp('grid6').store.data.length);
alert(Ext.getCmp('grid6').store.data.itemAt(0).get('price'));
odin.reSetSelectData('aab009',[
{key:'1',value:'军人'},
{key:'2',value:'农民'},
{key:'3',value:'医生'},
{key:'4',value:'无业者'},
{key:'5',value:'软件'}
]);

alert(document.all('aab009').value)
Ext.getCmp('grid6').store.data.itemAt(0).set('price',40);" colspan="6" cols="120" rows="10">

    </odin:textarea>
   <td>
   <script>
    function doFun()
	{
	     //alert(document.all('aab011').value);
	     eval(document.all('aab011').value);
	}
	var doChange = function(){
	    alert(1);
	}
   </script>
   <odin:button text="执行" handler ="doFun" /> </td>
 </tr>
</table> 
<table border="0" id="myform" align="center" width="750"  cellpadding="0" cellspacing="0">
   <tr>
    <td width="500"><odin:button text="打印单据" handler ="doSave"/></td>
    <td></td>
    <td width="40"><odin:button text="操作日志" handler ="doSave" /></td>
    <td width="40"><odin:button text="&nbsp;&nbsp;&nbsp;&nbsp;清屏&nbsp;&nbsp;&nbsp;&nbsp;" handler ="doSave" /></td>
    <td width="40"><odin:button text="保存" handler ="doSave" /></td>
    <td width="40"><odin:button text="关闭" handler ="doSave" /></td>
   </tr>
</table>  
<odin:checkBoxGroup property="mycheck" data="['name1', '身份证'],['name2', '毕业证'],['name3', '军官正']"/>
</odin:base>
</body>
</html>

