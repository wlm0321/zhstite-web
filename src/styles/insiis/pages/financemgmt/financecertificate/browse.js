
function renderDigest(value, params, record, rowIndex, colIndex, ds){
		if(value==null || value ==''){
			value = '';
		}
    	return "<font color='#009933'><a style='text-decoration:none' href='javascript:void(0);' title='"+value+"'>"+value+"</a></font>";
}

function sum(){
	var i = 0;
	var times = 0.00
	var sum = 0.00;
	var grid = odin.ext.getCmp('browselist');
	var view  = grid.getView();
	for(var j=0;j<grid.store.getCount();j++){
		i++;
		sum += grid.store.getAt(j).get('ead143');
		times += grid.store.getAt(j).get('ead144');	
	}
	document.all.times.value = odin.round(times,2);
	document.all.sum.value = odin.round(sum,2);
}

function BrowseFinanceCertificateSuccess(response){
	var browselistStore = Ext.getCmp("browselist").store;
		if (response.data != null && response.data !='') {
			var browselistData = Array(response.data.length);
			for (var i = 0; i < response.data.length; i++) {
				browselistData[i] = new Ext.data.Record({});
				browselistData[i].data.ead142 = response.data[i].ead142;
				browselistData[i].data.ead004 = response.data[i].ead004;
				browselistData[i].data.ead143 = response.data[i].ead143;
				browselistData[i].data.ead144 = response.data[i].ead144;
				browselistData[i].data.eaz052 = response.data[i].eaz052;
				browselistData[i].data.ead131 = response.data[i].ead131;	
				browselistData[i].data.ead145 = response.data[i].ead145;
				browselistData[i].data.ead146 = response.data[i].ead146;
				browselistData[i].data.ead147 = response.data[i].ead147;
				browselistData[i].data.ead148 = response.data[i].ead148;
				browselistData[i].data.ead011 = response.data[i].ead011;
				browselistData[i].data.ead030 = response.data[i].ead030;
			}
			browselistStore.removeAll();
			browselistStore.add(browselistData);
		}else{
			browselistStore.removeAll();		
		}
		sum();
}

function sure(){
	odin.confirm('是否确定制作财务凭证？',function(btn){     
	if(btn=='ok'){
		window.returnValue = true;
		window.close();		
	}else{
		window.returnValue = false;
		window.close();
	}
	},'提示');
}


function cancel(){
 window.returnValue = false;
 window.close();
}

