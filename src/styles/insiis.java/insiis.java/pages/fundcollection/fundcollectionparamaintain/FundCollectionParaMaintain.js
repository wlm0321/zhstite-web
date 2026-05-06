function openaaa121(){
    var a = document.all.aaa121.value;
	var rs=window.showModalDialog(contextPath+"/pages/common/v_aa10.jsp?aaa100=AAA121&hidden="+a,null,"help:no;status:no;dialogWidth:50;dialogHeight:35");
	if(rs!=null){
		document.all.aaa121_s.value = rs.value;
		document.all.aaa121.value = rs.key; 
		}
}
function search(){
   query(searchSucc,null);
}

function searchSucc(response){
   var ad30Store = Ext.getCmp("ad30").store;
   var ad30Data = Array(response.data.length);
	for (var i = 0; i < response.data.length; i++) {
		ad30Data[i] = new Ext.data.Record({});
		ad30Data[i].data.aaa121_s = response.data[i].aaa121_s;
		ad30Data[i].data.aaa121= response.data[i].aaa121;	
		ad30Data[i].data.eaa020 = response.data[i].eaa020;	
			}
			ad30Store.removeAll();
			ad30Store.add(ad30Data);
}
function clear(){
  odin.reset();
}

function doubleclick(grid,rowIndex){
 document.all.aaa121_s.value=grid.store.getAt(rowIndex).get('aaa121_s');
 document.all.aaa121.value=grid.store.getAt(rowIndex).get('aaa121');
 document.all.eaa020.value=grid.store.getAt(rowIndex).get('eaa020');
}
function save(){
  odin.submit(document.fundCollectionParaMaintainForm,succ);
}
function succ(){
  odin.alert("保存成功",doOther);
}
function doOther(){
 document.all.aaa121_s.value="";
  document.all.aaa121.value=""
  document.all.eaa020.value=""
  query(searchSucc,null);
}

